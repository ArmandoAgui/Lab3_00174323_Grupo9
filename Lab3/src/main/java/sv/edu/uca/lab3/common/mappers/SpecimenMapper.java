package sv.edu.uca.lab3.common.mappers;

import java.util.UUID;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Component;
import sv.edu.uca.lab3.domain.dto.request.CreateSpecimenRequest;
import sv.edu.uca.lab3.domain.dto.request.UpdateSpecimenRequest;
import sv.edu.uca.lab3.domain.dto.response.pageable.PageableResponse;
import sv.edu.uca.lab3.domain.dto.response.specimen.SpecimenResponse;
import sv.edu.uca.lab3.domain.entities.Specimen;

@Component
public class SpecimenMapper {

    public Specimen toEntityCreate(CreateSpecimenRequest request) {
        return Specimen.builder()
                .name(request.getName())
                .region(request.getRegion())
                .dangerLevel(request.getDangerLevel())
                .isFriendly(request.getIsFriendly())
                .build();
    }

    public Specimen toEntityUpdate(UpdateSpecimenRequest request, UUID id) {
        return Specimen.builder()
                .id(id)
                .name(request.getName())
                .region(request.getRegion())
                .dangerLevel(request.getDangerLevel())
                .isFriendly(request.getIsFriendly())
                .build();
    }

    public SpecimenResponse toDto(Specimen specimen) {
        return SpecimenResponse.builder()
                .id(specimen.getId())
                .name(specimen.getName())
                .region(specimen.getRegion())
                .dangerLevel(specimen.getDangerLevel())
                .isFriendly(specimen.getIsFriendly())
                .build();
    }

    public PageableResponse<SpecimenResponse> toDtoPage(Page<Specimen> page) {
        Page<SpecimenResponse> dtoPage = page.map(this::toDto);

        return PageableResponse.<SpecimenResponse>builder()
                .content(dtoPage.getContent())
                .page(dtoPage.getNumber())
                .size(dtoPage.getSize())
                .totalElements(dtoPage.getTotalElements())
                .totalPages(dtoPage.getTotalPages())
                .last(dtoPage.isLast())
                .first(dtoPage.isFirst())
                .build();
    }
}
