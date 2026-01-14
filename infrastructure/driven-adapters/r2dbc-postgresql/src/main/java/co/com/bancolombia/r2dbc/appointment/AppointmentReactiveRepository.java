package co.com.bancolombia.r2dbc.appointment;

import org.springframework.data.repository.query.ReactiveQueryByExampleExecutor;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.data.repository.reactive.ReactiveSortingRepository;
import reactor.core.publisher.Mono;

import java.util.UUID;

public interface AppointmentReactiveRepository extends ReactiveCrudRepository<Appointment, UUID>, ReactiveSortingRepository<Appointment, UUID>, ReactiveQueryByExampleExecutor<Appointment> {


}
