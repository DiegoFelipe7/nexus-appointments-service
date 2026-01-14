package co.com.bancolombia.model.shared.pagination;

import co.com.bancolombia.model.shared.enums.AppointmentStatus;
import lombok.*;
import lombok.experimental.SuperBuilder;

import java.time.LocalDateTime;


@Getter
@EqualsAndHashCode(callSuper = true)
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
public class QueryParamsAppointment extends QueryParams {
    private LocalDateTime startDate;
    private LocalDateTime endDate;
    private AppointmentStatus status;
    private String documentType;
    private String documentNumber;
}
