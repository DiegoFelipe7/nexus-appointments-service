package co.com.bancolombia.http.adapter;


import co.com.bancolombia.http.operations.HttpService;
import co.com.bancolombia.model.external.gateways.ExternalWebRepository;
import co.com.bancolombia.model.external.model.DoctorModel;
import co.com.bancolombia.model.external.model.MedicalServiceModel;
import co.com.bancolombia.model.external.model.PatientModel;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Mono;

import java.util.Map;
import java.util.UUID;

@Repository
@RequiredArgsConstructor
public class HttpAdapter implements ExternalWebRepository {
    private final HttpService httpService;

    @Override
    public Mono<PatientModel> getPatientById(String id) {
        return this.httpService.get(
                "/patients/" + id,
                PatientModel.class,
                Map.of("Content-Type", "application/json")
        );
    }

    @Override
    public Mono<MedicalServiceModel> getMedicalServiceById(UUID id) {
        return this.httpService.get(
                "/medical-services/" + id,
                MedicalServiceModel.class,
                Map.of("Content-Type", "application/json")
        );
    }

    @Override
    public Mono<DoctorModel> getDoctorById(UUID id) {
        return this.httpService.get(
                "/doctors/" + id,
                DoctorModel.class,
                Map.of("Content-Type", "application/json")
        );
    }
}
