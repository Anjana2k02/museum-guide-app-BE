package com.property.management.mapper;

import com.property.management.dto.PropertyRequest;
import com.property.management.dto.PropertyResponse;
import com.property.management.entity.Owner;
import com.property.management.entity.Property;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class PropertyMapper {

    private final OwnerMapper ownerMapper;
    private final UnitMapper unitMapper;
    private final FileDocumentMapper fileDocumentMapper;

    public Property toEntity(PropertyRequest request, Owner owner) {
        if (request == null) {
            return null;
        }

        Property property = new Property();
        property.setPropertyName(request.getPropertyName());
        property.setAddress(request.getAddress());
        property.setOwner(owner);
        property.setType(request.getType());
        property.setStatus(request.getStatus());

        return property;
    }

    public PropertyResponse toResponse(Property property) {
        if (property == null) {
            return null;
        }

        PropertyResponse response = new PropertyResponse();
        response.setId(property.getId());
        response.setPropertyName(property.getPropertyName());
        response.setAddress(property.getAddress());
        response.setOwner(ownerMapper.toResponse(property.getOwner()));
        response.setType(property.getType());
        response.setStatus(property.getStatus());

        if (property.getUnits() != null) {
            response.setUnits(property.getUnits().stream()
                    .map(unitMapper::toResponse)
                    .collect(Collectors.toList()));
        }

        if (property.getDocuments() != null) {
            response.setDocuments(property.getDocuments().stream()
                    .map(fileDocumentMapper::toResponse)
                    .collect(Collectors.toList()));
        }

        return response;
    }

    public void updateEntity(PropertyRequest request, Property property, Owner owner) {
        if (request == null || property == null) {
            return;
        }

        property.setPropertyName(request.getPropertyName());
        property.setAddress(request.getAddress());
        property.setOwner(owner);
        property.setType(request.getType());
        property.setStatus(request.getStatus());
    }
}
