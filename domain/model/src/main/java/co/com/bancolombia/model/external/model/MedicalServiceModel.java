package co.com.bancolombia.model.external.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.UUID;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder(toBuilder = true)
public class MedicalServiceModel {
    private UUID id;
    private String name;
    private BigDecimal price;
    private Long durationInMinutes;
}