package com.property.management.service;

import com.property.management.dto.OwnerRequest;
import com.property.management.dto.OwnerResponse;
import com.property.management.entity.Owner;
import com.property.management.mapper.OwnerMapper;
import com.property.management.repository.OwnerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional
public class OwnerService {

    private final OwnerRepository ownerRepository;
    private final OwnerMapper ownerMapper;

    public Page<OwnerResponse> getAllOwners(String search, Pageable pageable) {
        Page<Owner> owners;
        if (search != null && !search.trim().isEmpty()) {
            owners = ownerRepository.findByFirstNameContainingIgnoreCaseOrLastNameContainingIgnoreCaseOrEmailContainingIgnoreCase(
                    search, search, search, pageable);
        } else {
            owners = ownerRepository.findAll(pageable);
        }
        return owners.map(ownerMapper::toResponse);
    }

    public OwnerResponse getOwnerById(Long id) {
        Owner owner = ownerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Owner not found with id: " + id));
        return ownerMapper.toResponse(owner);
    }

    public OwnerResponse createOwner(OwnerRequest request) {
        Owner owner = ownerMapper.toEntity(request);
        Owner savedOwner = ownerRepository.save(owner);
        return ownerMapper.toResponse(savedOwner);
    }

    public OwnerResponse updateOwner(Long id, OwnerRequest request) {
        Owner owner = ownerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Owner not found with id: " + id));
        ownerMapper.updateEntity(request, owner);
        Owner updatedOwner = ownerRepository.save(owner);
        return ownerMapper.toResponse(updatedOwner);
    }

    public void deleteOwner(Long id) {
        if (!ownerRepository.existsById(id)) {
            throw new RuntimeException("Owner not found with id: " + id);
        }
        ownerRepository.deleteById(id);
    }
}
