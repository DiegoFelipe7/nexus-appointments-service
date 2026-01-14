package co.com.bancolombia.r2dbc.appointment;

import co.com.bancolombia.model.appointment.AppointmentModel;
import co.com.bancolombia.model.appointment.gateways.AppointmentRepository;
import co.com.bancolombia.model.shared.constants.HttpStatus;
import co.com.bancolombia.model.shared.exception.NexusException;
import co.com.bancolombia.model.shared.pagination.PagingResult;
import co.com.bancolombia.model.shared.pagination.QueryParams;
import co.com.bancolombia.model.shared.pagination.QueryParamsAppointment;
import co.com.bancolombia.r2dbc.appointment.mapper.AppointmentMapper;
import co.com.bancolombia.r2dbc.filter.PagingExecutor;
import co.com.bancolombia.r2dbc.helper.ReactiveAdapterOperations;
import org.reactivecommons.utils.ObjectMapper;
import org.springframework.data.domain.Sort;
import org.springframework.data.r2dbc.core.R2dbcEntityTemplate;
import org.springframework.data.relational.core.query.Criteria;
import org.springframework.data.relational.core.query.Query;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Mono;

import java.time.LocalDateTime;
import java.util.UUID;

@Repository
public class AppointmentRepositoryAdapter extends ReactiveAdapterOperations<
        AppointmentModel,
        Appointment,
        UUID,
        AppointmentReactiveRepository
        > implements AppointmentRepository {
    private final R2dbcEntityTemplate template;

    public AppointmentRepositoryAdapter(AppointmentReactiveRepository repository, ObjectMapper mapper, R2dbcEntityTemplate template) {
        super(repository, mapper, d -> mapper.map(d, AppointmentModel.AppointmentModelBuilder.class).build());
        this.template = template;
    }

    @Override
    public Mono<PagingResult<AppointmentModel>> findAll(QueryParamsAppointment queryParams) {
        Criteria criteria = Criteria.empty();
        if (queryParams.getStartDate() != null && queryParams.getEndDate() != null) {
            criteria = criteria
                    .and("start_at").greaterThanOrEquals(queryParams.getStartDate())
                    .and("end_at").lessThanOrEquals(queryParams.getEndDate());
        }

        if (queryParams.getDocumentType() != null && queryParams.getDocumentNumber() != null) {
            criteria = criteria
                    .and("patient_document_type").is(queryParams.getDocumentType())
                    .and("patient_document_number").is(queryParams.getDocumentNumber());
        }

        if (queryParams.getStatus() != null) {
            criteria = criteria
                    .and("status").is(queryParams.getStatus().name());
        }

        if (!queryParams.getSearchKey().isEmpty()) {
            criteria = criteria
                    .and("patient_name").like("%" + queryParams.getSearchKey() + "%");
        }


        Query query = Query.query(criteria)
                .sort(Sort.by(Sort.DEFAULT_DIRECTION, queryParams.getSortField()))
                .limit(queryParams.getPage())
                .offset(queryParams.getSize());


        return PagingExecutor.execute(
                queryParams,
                template.select(query, Appointment.class).collectList(),
                this.repository.count(),
                AppointmentMapper::mapToModel
        );

    }

    @Override
    public Mono<Boolean> existsOverlappingAppointment(UUID doctorId, UUID medicalServiceId, String patientId, LocalDateTime startDate, LocalDateTime endDate) {
        Criteria criteria = Criteria
                .where("doctor_id").is(doctorId)
                .and("medical_service_id").is(medicalServiceId)
                .and("patient_id").is(patientId)
                .and("start_at").greaterThan(startDate)
                .and("end_at").lessThan(endDate);

        Query query = Query.query(criteria);
        return template.count(query, Appointment.class).map(ele -> ele > 0);
    }

    @Override
    public Mono<AppointmentModel> findById(UUID id) {
        return super.findById(id)
                .switchIfEmpty(Mono.error(new NexusException("LA CITA NO EXISTE", HttpStatus.NOT_FOUND)));
    }

    @Override
    public Mono<AppointmentModel> save(AppointmentModel entity) {
        return super.save(entity);
    }
}
