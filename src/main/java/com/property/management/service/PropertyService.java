package com.property.management.service;

import com.property.management.dto.PropertyRequest;
import com.property.management.dto.PropertyResponse;
import com.property.management.entity.Owner;
import com.property.management.entity.Property;
import com.property.management.mapper.PropertyMapper;
import com.property.management.repository.OwnerRepository;
import com.property.management.repository.PropertyRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional
public class PropertyService {

    private final PropertyRepository propertyRepository;
    private final OwnerRepository ownerRepository;
    private final PropertyMapper propertyMapper;

    public Page<PropertyResponse> getAllProperties(String search, Pageable pageable) {
        Page<Property> properties;
        if (search != null && !search.trim().isEmpty()) {
            properties = propertyRepository.findByPropertyNameContainingIgnoreCaseOrAddressContainingIgnoreCase(
                    search, search, pageable);
        } else {
            properties = propertyRepository.findAll(pageable);
        }
        return properties.map(propertyMapper::toResponse);
    }

    public PropertyResponse getPropertyById(Long id) {
        Property property = propertyRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Property not found with id: " + id));
        return propertyMapper.toResponse(property);
    }

    public PropertyResponse createProperty(PropertyRequest request) {
        Owner owner = ownerRepository.findById(request.getOwnerId())
                .orElseThrow(() -> new RuntimeException("Owner not found with id: " + request.getOwnerId()));

        Property property = propertyMapper.toEntity(request, owner);
        Property savedProperty = propertyRepository.save(property);
        return propertyMapper.toResponse(savedProperty);
    }

    public PropertyResponse updateProperty(Long id, PropertyRequest request) {
        Property property = propertyRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Property not found with id: " + id));

        Owner owner = ownerRepository.findById(request.getOwnerId())
                .orElseThrow(() -> new RuntimeException("Owner not found with id: " + request.getOwnerId()));

        propertyMapper.updateEntity(request, property, owner);
        Property updatedProperty = propertyRepository.save(property);
        return propertyMapper.toResponse(updatedProperty);
    }

    public ResponseEntity<?> deleteProperty(Long id) {
        if (!propertyRepository.existsById(id)) {
            throw new RuntimeException("Property not found with id: " + id);
        }
        propertyRepository.deleteById(id);
        return ResponseEntity.ok().build();
    }
}
