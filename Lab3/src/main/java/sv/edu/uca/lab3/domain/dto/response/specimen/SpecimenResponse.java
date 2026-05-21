package sv.edu.uca.lab3.domain.dto.response.specimen;

import java.util.UUID;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SpecimenResponse {

    private UUID id;

    private String name;

    private String region;

    private Integer dangerLevel;

    private Boolean isFriendly;
}
