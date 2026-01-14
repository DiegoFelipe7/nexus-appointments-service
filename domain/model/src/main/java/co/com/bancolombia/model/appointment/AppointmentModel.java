package co.com.bancolombia.model.appointment;

import co.com.bancolombia.model.shared.enums.AppointmentStatus;
import lombok.*;

import java.time.LocalDateTime;
import java.util.UUID;


@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder(toBuilder = true)
public class AppointmentModel {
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

    public void generateSearchKey() {
        this.searchKey = String.format("%s|%s|%s|%s|%s|%s|", documentNumber, patientName, doctorName, medicalServiceName, startAt, status);
    }
}
