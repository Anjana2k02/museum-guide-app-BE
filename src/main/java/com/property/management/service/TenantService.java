package com.property.management.service;

import com.property.management.dto.TenantRequest;
import com.property.management.dto.TenantResponse;
import com.property.management.entity.Tenant;
import com.property.management.entity.Unit;
import com.property.management.mapper.TenantMapper;
import com.property.management.repository.TenantRepository;
import com.property.management.repository.UnitRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional
public class TenantService {

    private final TenantRepository tenantRepository;
    private final UnitRepository unitRepository;
    private final TenantMapper tenantMapper;

    public Page<TenantResponse> getAllTenants(String search, Pageable pageable) {
        Page<Tenant> tenants;
        if (search != null && !search.trim().isEmpty()) {
            tenants = tenantRepository.findByFirstNameContainingIgnoreCaseOrLastNameContainingIgnoreCaseOrEmailContainingIgnoreCase(
                    search, search, search, pageable);
        } else {
            tenants = tenantRepository.findAll(pageable);
        }
        return tenants.map(tenantMapper::toResponse);
    }

    public TenantResponse getTenantById(Long id) {
        Tenant tenant = tenantRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Tenant not found with id: " + id));
        return tenantMapper.toResponse(tenant);
    }

    public TenantResponse createTenant(TenantRequest request) {
        Unit unit = null;
        if (request.getUnitId() != null) {
            unit = unitRepository.findById(request.getUnitId())
                    .orElseThrow(() -> new RuntimeException("Unit not found with id: " + request.getUnitId()));
        }

        Tenant tenant = tenantMapper.toEntity(request, unit);
        Tenant savedTenant = tenantRepository.save(tenant);
        return tenantMapper.toResponse(savedTenant);
    }

    public TenantResponse updateTenant(Long id, TenantRequest request) {
        Tenant tenant = tenantRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Tenant not found with id: " + id));

        Unit unit = null;
        if (request.getUnitId() != null) {
            unit = unitRepository.findById(request.getUnitId())
                    .orElseThrow(() -> new RuntimeException("Unit not found with id: " + request.getUnitId()));
        }

        tenantMapper.updateEntity(request, tenant, unit);
        Tenant updatedTenant = tenantRepository.save(tenant);
        return tenantMapper.toResponse(updatedTenant);
    }

    public void deleteTenant(Long id) {
        if (!tenantRepository.existsById(id)) {
            throw new RuntimeException("Tenant not found with id: " + id);
        }
        tenantRepository.deleteById(id);
    }
}
