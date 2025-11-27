package com.property.management.service;

import com.property.management.dto.UnitRequest;
import com.property.management.dto.UnitResponse;
import com.property.management.entity.Property;
import com.property.management.entity.Unit;
import com.property.management.mapper.UnitMapper;
import com.property.management.repository.PropertyRepository;
import com.property.management.repository.UnitRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional
public class UnitService {

    private final UnitRepository unitRepository;
    private final PropertyRepository propertyRepository;
    private final UnitMapper unitMapper;

    public Page<UnitResponse> getAllUnits(String search, Pageable pageable) {
        Page<Unit> units;
        if (search != null && !search.trim().isEmpty()) {
            units = unitRepository.findByUnitNumberContainingIgnoreCaseOrStatusContainingIgnoreCase(
                    search, search, pageable);
        } else {
            units = unitRepository.findAll(pageable);
        }
        return units.map(unitMapper::toResponse);
    }

    public UnitResponse getUnitById(Long id) {
        Unit unit = unitRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Unit not found with id: " + id));
        return unitMapper.toResponse(unit);
    }

    public UnitResponse createUnit(UnitRequest request) {
        Property property = propertyRepository.findById(request.getPropertyId())
                .orElseThrow(() -> new RuntimeException("Property not found with id: " + request.getPropertyId()));

        Unit unit = unitMapper.toEntity(request, property);
        Unit savedUnit = unitRepository.save(unit);
        return unitMapper.toResponse(savedUnit);
    }

    public UnitResponse updateUnit(Long id, UnitRequest request) {
        Unit unit = unitRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Unit not found with id: " + id));

        Property property = propertyRepository.findById(request.getPropertyId())
                .orElseThrow(() -> new RuntimeException("Property not found with id: " + request.getPropertyId()));

        unitMapper.updateEntity(request, unit, property);
        Unit updatedUnit = unitRepository.save(unit);
        return unitMapper.toResponse(updatedUnit);
    }

    public void deleteUnit(Long id) {
        if (!unitRepository.existsById(id)) {
            throw new RuntimeException("Unit not found with id: " + id);
        }
        unitRepository.deleteById(id);
    }
}
