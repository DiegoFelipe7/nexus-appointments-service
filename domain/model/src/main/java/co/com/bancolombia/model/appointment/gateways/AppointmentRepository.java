package co.com.bancolombia.model.appointment.gateways;

import co.com.bancolombia.model.appointment.AppointmentModel;
import co.com.bancolombia.model.shared.pagination.PagingResult;
import co.com.bancolombia.model.shared.pagination.QueryParams;
import co.com.bancolombia.model.shared.pagination.QueryParamsAppointment;
import reactor.core.publisher.Mono;

import java.time.LocalDateTime;
import java.util.UUID;

public interface AppointmentRepository {
    Mono<PagingResult<AppointmentModel>> findAll(QueryParamsAppointment queryParams);

    Mono<AppointmentModel> findById(UUID id);

    Mono<AppointmentModel> save(AppointmentModel documentType);

    Mono<Boolean> existsOverlappingAppointment(UUID doctorId, UUID medicalServiceId, String patientId, LocalDateTime startDate, LocalDateTime endDate);


}
