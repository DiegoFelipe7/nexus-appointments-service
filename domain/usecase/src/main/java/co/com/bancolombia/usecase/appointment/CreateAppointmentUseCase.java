package co.com.bancolombia.usecase.appointment;

import co.com.bancolombia.model.appointment.AppointmentModel;
import co.com.bancolombia.model.appointment.gateways.AppointmentRepository;
import co.com.bancolombia.model.external.gateways.ExternalWebRepository;
import co.com.bancolombia.model.shared.constants.HttpStatus;
import co.com.bancolombia.model.shared.exception.NexusException;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;

import java.util.function.Function;

@RequiredArgsConstructor
public class CreateAppointmentUseCase implements Function<AppointmentModel, Mono<AppointmentModel>> {
    private final AppointmentRepository repository;
    private final ExternalWebRepository webRepository;

    @Override
    public Mono<AppointmentModel> apply(AppointmentModel appointmentModel) {
        return Mono.zip(
                        webRepository.getPatientById(appointmentModel.getPatientId()),
                        webRepository.getDoctorById(appointmentModel.getDoctorId()),
                        webRepository.getMedicalServiceById(appointmentModel.getMedicalServiceId())
                )
                .flatMap(tuple -> {
                    var patient = tuple.getT1();
                    var doctor = tuple.getT2();
                    var medicalService = tuple.getT3();
                    return repository.existsOverlappingAppointment(
                                    appointmentModel.getDoctorId(),
                                    appointmentModel.getMedicalServiceId(),
                                    appointmentModel.getPatientId(),
                                    appointmentModel.getStartAt(),
                                    appointmentModel.getStartAt().plusMinutes(medicalService.getDurationInMinutes()))
                            .flatMap(exists -> {
                                if (exists) {
                                    return Mono.error(new NexusException("YA EXISTE UNA CITA REGISTRADA EN ESA HORA", HttpStatus.BAD_REQUEST));
                                } else {
                                    appointmentModel.setDoctorName(doctor.getFirstName() + " " + doctor.getLastName());
                                    appointmentModel.setPatientName(patient.getPersonalInfo().getFirstName() + " " + patient.getPersonalInfo().getLastName());
                                    appointmentModel.setDocumentNumber(patient.getPersonalInfo().getDocumentNumber());
                                    appointmentModel.setMedicalServiceName(medicalService.getName());
                                    appointmentModel.setEndAt(appointmentModel.getStartAt().plusMinutes(medicalService.getDurationInMinutes()));
                                    appointmentModel.generateSearchKey();
                                    return repository.save(appointmentModel);
                                }
                            });

                });

    }
}
