package co.com.bancolombia.r2dbc.appointment;

import co.com.bancolombia.model.shared.enums.AppointmentStatus;
import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder(toBuilder = true)
@Table(name = "appointments")
public class Appointment {
    @Id
    private UUID id;
    private UUID branchId;
    private UUID doctorId;
    private UUID medicalServiceId;
    private String medicalServiceName;
    private String patientId;
    private String doctorName;
    private String patientName;
    private String documentType;
    private String documentNumber;
    private LocalDateTime startAt;
    private LocalDateTime endAt;
    private AppointmentStatus status;
    private String notes;
    private String searchKey;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
