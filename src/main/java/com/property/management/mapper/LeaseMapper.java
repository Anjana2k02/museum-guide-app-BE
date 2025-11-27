package com.property.management.mapper;

import com.property.management.dto.LeaseRequest;
import com.property.management.dto.LeaseResponse;
import com.property.management.entity.Lease;
import com.property.management.entity.Tenant;
import com.property.management.entity.Unit;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class LeaseMapper {

    private final TenantMapper tenantMapper;
    private final UnitMapper unitMapper;

    public Lease toEntity(LeaseRequest request, Tenant tenant, Unit unit) {
        if (request == null) {
            return null;
        }

        Lease lease = new Lease();
        lease.setTenant(tenant);
        lease.setUnit(unit);
        lease.setRentAmount(request.getRentAmount());
        lease.setDepositAmount(request.getDepositAmount());
        lease.setStartDate(request.getStartDate());
        lease.setEndDate(request.getEndDate());
        lease.setStatus(request.getStatus());

        return lease;
    }

    public LeaseResponse toResponse(Lease lease) {
        if (lease == null) {
            return null;
        }

        LeaseResponse response = new LeaseResponse();
        response.setId(lease.getId());
        response.setTenant(tenantMapper.toResponse(lease.getTenant()));
        response.setUnit(unitMapper.toResponse(lease.getUnit()));
        response.setRentAmount(lease.getRentAmount());
        response.setDepositAmount(lease.getDepositAmount());
        response.setStartDate(lease.getStartDate());
        response.setEndDate(lease.getEndDate());
        response.setStatus(lease.getStatus());

        return response;
    }

    public void updateEntity(LeaseRequest request, Lease lease, Tenant tenant, Unit unit) {
        if (request == null || lease == null) {
            return;
        }

        lease.setTenant(tenant);
        lease.setUnit(unit);
        lease.setRentAmount(request.getRentAmount());
        lease.setDepositAmount(request.getDepositAmount());
        lease.setStartDate(request.getStartDate());
        lease.setEndDate(request.getEndDate());
        lease.setStatus(request.getStatus());
    }
}
