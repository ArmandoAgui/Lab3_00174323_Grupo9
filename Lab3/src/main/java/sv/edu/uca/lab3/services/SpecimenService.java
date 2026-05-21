package sv.edu.uca.lab3.services;

import java.util.UUID;
import sv.edu.uca.lab3.domain.dto.request.CreateSpecimenRequest;
import sv.edu.uca.lab3.domain.dto.request.UpdateSpecimenRequest;
import sv.edu.uca.lab3.domain.dto.response.pageable.PageableResponse;
import sv.edu.uca.lab3.domain.dto.response.specimen.SpecimenResponse;

public interface SpecimenService {

    SpecimenResponse create(CreateSpecimenRequest request);

    PageableResponse<SpecimenResponse> findAll(int page, int size, String sortBy, String sortOrder);

    SpecimenResponse findById(UUID id);

    SpecimenResponse update(UUID id, UpdateSpecimenRequest request);

    void delete(UUID id);
}
