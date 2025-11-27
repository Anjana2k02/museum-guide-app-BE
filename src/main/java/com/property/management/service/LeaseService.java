package com.property.management.service;

import com.property.management.dto.LeaseRequest;
import com.property.management.dto.LeaseResponse;
import com.property.management.entity.Lease;
import com.property.management.entity.Tenant;
import com.property.management.entity.Unit;
import com.property.management.mapper.LeaseMapper;
import com.property.management.repository.LeaseRepository;
import com.property.management.repository.TenantRepository;
import com.property.management.repository.UnitRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class LeaseService {

    private final LeaseRepository leaseRepository;
    private final TenantRepository tenantRepository;
    private final UnitRepository unitRepository;
    private final LeaseMapper leaseMapper;

    public Page<LeaseResponse> getAllLeases(String search, Pageable pageable) {
        Page<Lease> leases;
        if (search != null && !search.trim().isEmpty()) {
            leases = leaseRepository.findByStatusContainingIgnoreCase(search, pageable);
        } else {
            leases = leaseRepository.findAll(pageable);
        }
        return leases.map(leaseMapper::toResponse);
    }

    public LeaseResponse getLeaseById(Long id) {
        Lease lease = leaseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Lease not found with id: " + id));
        return leaseMapper.toResponse(lease);
    }

    public LeaseResponse createLease(LeaseRequest request) {
        Tenant tenant = tenantRepository.findById(request.getTenantId())
                .orElseThrow(() -> new RuntimeException("Tenant not found with id: " + request.getTenantId()));

        Unit unit = unitRepository.findById(request.getUnitId())
                .orElseThrow(() -> new RuntimeException("Unit not found with id: " + request.getUnitId()));

        if (request.getEndDate().isBefore(request.getStartDate())) {
            throw new RuntimeException("Lease end date cannot be before start date");
        }

        List<Lease> overlappingLeases = leaseRepository.findOverlappingLeases(
                request.getUnitId(), request.getStartDate(), request.getEndDate());

        if (!overlappingLeases.isEmpty()) {
            throw new RuntimeException("Unit already has an active lease for the specified date range");
        }

        Lease lease = leaseMapper.toEntity(request, tenant, unit);
        Lease savedLease = leaseRepository.save(lease);
        return leaseMapper.toResponse(savedLease);
    }

    public LeaseResponse updateLease(Long id, LeaseRequest request) {
        Lease lease = leaseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Lease not found with id: " + id));

        Tenant tenant = tenantRepository.findById(request.getTenantId())
                .orElseThrow(() -> new RuntimeException("Tenant not found with id: " + request.getTenantId()));

        Unit unit = unitRepository.findById(request.getUnitId())
                .orElseThrow(() -> new RuntimeException("Unit not found with id: " + request.getUnitId()));

        if (request.getEndDate().isBefore(request.getStartDate())) {
            throw new RuntimeException("Lease end date cannot be before start date");
        }

        leaseMapper.updateEntity(request, lease, tenant, unit);
        Lease updatedLease = leaseRepository.save(lease);
        return leaseMapper.toResponse(updatedLease);
    }

    public void deleteLease(Long id) {
        if (!leaseRepository.existsById(id)) {
            throw new RuntimeException("Lease not found with id: " + id);
        }
        leaseRepository.deleteById(id);
    }
}
