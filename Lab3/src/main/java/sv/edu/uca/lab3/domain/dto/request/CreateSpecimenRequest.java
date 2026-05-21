package sv.edu.uca.lab3.domain.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CreateSpecimenRequest {

    @NotBlank(message = "name is required")
    private String name;

    @NotBlank(message = "region is required")
    private String region;

    @NotNull(message = "dangerLevel is required")
    private Integer dangerLevel;

    @NotNull(message = "isFriendly is required")
    private Boolean isFriendly;
}
