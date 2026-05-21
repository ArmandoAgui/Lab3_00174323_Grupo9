package sv.edu.uca.lab3.services.impl;

import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import sv.edu.uca.lab3.common.mappers.SpecimenMapper;
import sv.edu.uca.lab3.domain.dto.request.CreateSpecimenRequest;
import sv.edu.uca.lab3.domain.dto.request.UpdateSpecimenRequest;
import sv.edu.uca.lab3.domain.dto.response.pageable.PageableResponse;
import sv.edu.uca.lab3.domain.dto.response.specimen.SpecimenResponse;
import sv.edu.uca.lab3.domain.entities.Specimen;
import sv.edu.uca.lab3.exceptions.ResourceNotFoundException;
import sv.edu.uca.lab3.repositories.SpecimenRepository;
import sv.edu.uca.lab3.services.SpecimenService;

@Service
@RequiredArgsConstructor
public class SpecimenServiceImpl implements SpecimenService {

    private static final String SPECIMEN_NOT_FOUND = "Specimen not found in Sheikah Slate records";

    private final SpecimenRepository specimenRepository;
    private final SpecimenMapper specimenMapper;

    @Override
    @Transactional
    public SpecimenResponse create(CreateSpecimenRequest request) {
        Specimen specimen = specimenMapper.toEntityCreate(request);
        return specimenMapper.toDto(specimenRepository.save(specimen));
    }

    @Override
    @Transactional(readOnly = true)
    public PageableResponse<SpecimenResponse> findAll(int page, int size, String sortBy, String sortOrder) {
        Sort.Direction direction = Sort.Direction.fromOptionalString(sortOrder).orElse(Sort.Direction.ASC);
        Pageable pageable = PageRequest.of(page, size, Sort.by(direction, sortBy));

        return specimenMapper.toDtoPage(specimenRepository.findAll(pageable));
    }

    @Override
    @Transactional(readOnly = true)
    public SpecimenResponse findById(UUID id) {
        return specimenMapper.toDto(findSpecimenById(id));
    }

    @Override
    @Transactional
    public SpecimenResponse update(UUID id, UpdateSpecimenRequest request) {
        Specimen currentSpecimen = findSpecimenById(id);
        Specimen updatedSpecimen = specimenMapper.toEntityUpdate(request, currentSpecimen.getId());

        updatedSpecimen.setName(request.getName() != null ? request.getName() : currentSpecimen.getName());
        updatedSpecimen.setRegion(request.getRegion() != null ? request.getRegion() : currentSpecimen.getRegion());
        updatedSpecimen.setDangerLevel(request.getDangerLevel() != null
                ? request.getDangerLevel()
                : currentSpecimen.getDangerLevel());
        updatedSpecimen.setIsFriendly(request.getIsFriendly() != null
                ? request.getIsFriendly()
                : currentSpecimen.getIsFriendly());

        return specimenMapper.toDto(specimenRepository.save(updatedSpecimen));
    }

    @Override
    @Transactional
    public void delete(UUID id) {
        Specimen specimen = findSpecimenById(id);
        specimenRepository.delete(specimen);
    }

    private Specimen findSpecimenById(UUID id) {
        return specimenRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(SPECIMEN_NOT_FOUND));
    }
}
