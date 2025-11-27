package com.property.management.mapper;

import com.property.management.dto.TenantRequest;
import com.property.management.dto.TenantResponse;
import com.property.management.entity.Tenant;
import com.property.management.entity.Unit;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class TenantMapper {

    private final UnitMapper unitMapper;

    public Tenant toEntity(TenantRequest request, Unit unit) {
        if (request == null) {
            return null;
        }

        Tenant tenant = new Tenant();
        tenant.setFirstName(request.getFirstName());
        tenant.setLastName(request.getLastName());
        tenant.setEmail(request.getEmail());
        tenant.setPhoneNumber(request.getPhoneNumber());
        tenant.setUnit(unit);
        tenant.setLeaseStartDate(request.getLeaseStartDate());
        tenant.setLeaseEndDate(request.getLeaseEndDate());

        return tenant;
    }

    public TenantResponse toResponse(Tenant tenant) {
        if (tenant == null) {
            return null;
        }

        TenantResponse response = new TenantResponse();
        response.setId(tenant.getId());
        response.setFirstName(tenant.getFirstName());
        response.setLastName(tenant.getLastName());
        response.setEmail(tenant.getEmail());
        response.setPhoneNumber(tenant.getPhoneNumber());
        response.setUnit(unitMapper.toResponse(tenant.getUnit()));
        response.setLeaseStartDate(tenant.getLeaseStartDate());
        response.setLeaseEndDate(tenant.getLeaseEndDate());

        return response;
    }

    public void updateEntity(TenantRequest request, Tenant tenant, Unit unit) {
        if (request == null || tenant == null) {
            return;
        }

        tenant.setFirstName(request.getFirstName());
        tenant.setLastName(request.getLastName());
        tenant.setEmail(request.getEmail());
        tenant.setPhoneNumber(request.getPhoneNumber());
        tenant.setUnit(unit);
        tenant.setLeaseStartDate(request.getLeaseStartDate());
        tenant.setLeaseEndDate(request.getLeaseEndDate());
    }
}
