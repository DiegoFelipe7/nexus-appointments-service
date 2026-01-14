package co.com.bancolombia.model.external.gateways;

import co.com.bancolombia.model.external.model.DoctorModel;
import co.com.bancolombia.model.external.model.MedicalServiceModel;
import co.com.bancolombia.model.external.model.PatientModel;
import reactor.core.publisher.Mono;

import java.util.UUID;

public interface ExternalWebRepository {
    Mono<PatientModel> getPatientById(String id);
    Mono<MedicalServiceModel> getMedicalServiceById(UUID id);
    Mono<DoctorModel> getDoctorById(UUID id);
}