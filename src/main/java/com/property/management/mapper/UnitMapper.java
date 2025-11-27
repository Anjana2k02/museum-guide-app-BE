package com.property.management.mapper;

import com.property.management.dto.UnitRequest;
import com.property.management.dto.UnitResponse;
import com.property.management.entity.Property;
import com.property.management.entity.Unit;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class UnitMapper {

    private final FileDocumentMapper fileDocumentMapper;

    public Unit toEntity(UnitRequest request, Property property) {
        if (request == null) {
            return null;
        }

        Unit unit = new Unit();
        unit.setUnitNumber(request.getUnitNumber());
        unit.setProperty(property);
        unit.setSize(request.getSize());
        unit.setFloor(request.getFloor());
        unit.setStatus(request.getStatus());
        unit.setRent(request.getRent());

        return unit;
    }

    public UnitResponse toResponse(Unit unit) {
        if (unit == null) {
            return null;
        }

        UnitResponse response = new UnitResponse();
        response.setId(unit.getId());
        response.setUnitNumber(unit.getUnitNumber());
        response.setPropertyId(unit.getProperty() != null ? unit.getProperty().getId() : null);
        response.setSize(unit.getSize());
        response.setFloor(unit.getFloor());
        response.setStatus(unit.getStatus());
        response.setRent(unit.getRent());

        if (unit.getPhotos() != null) {
            response.setPhotos(unit.getPhotos().stream()
                    .map(fileDocumentMapper::toResponse)
                    .collect(Collectors.toList()));
        }

        return response;
    }

    public void updateEntity(UnitRequest request, Unit unit, Property property) {
        if (request == null || unit == null) {
            return;
        }

        unit.setUnitNumber(request.getUnitNumber());
        unit.setProperty(property);
        unit.setSize(request.getSize());
        unit.setFloor(request.getFloor());
        unit.setStatus(request.getStatus());
        unit.setRent(request.getRent());
    }
}
