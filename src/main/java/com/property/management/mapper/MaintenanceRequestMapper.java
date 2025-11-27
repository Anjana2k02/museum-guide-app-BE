package com.property.management.mapper;

import com.property.management.dto.MaintenanceRequestRequest;
import com.property.management.dto.MaintenanceRequestResponse;
import com.property.management.entity.MaintenanceRequest;
import com.property.management.entity.Unit;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class MaintenanceRequestMapper {

    private final UnitMapper unitMapper;

    public MaintenanceRequest toEntity(MaintenanceRequestRequest request, Unit unit) {
        if (request == null) {
            return null;
        }

        MaintenanceRequest maintenanceRequest = new MaintenanceRequest();
        maintenanceRequest.setUnit(unit);
        maintenanceRequest.setIssueType(request.getIssueType());
        maintenanceRequest.setDescription(request.getDescription());
        maintenanceRequest.setPriority(request.getPriority());
        maintenanceRequest.setAssignedTo(request.getAssignedTo());
        maintenanceRequest.setStatus(request.getStatus());
        maintenanceRequest.setCost(request.getCost());

        return maintenanceRequest;
    }

    public MaintenanceRequestResponse toResponse(MaintenanceRequest maintenanceRequest) {
        if (maintenanceRequest == null) {
            return null;
        }

        MaintenanceRequestResponse response = new MaintenanceRequestResponse();
        response.setId(maintenanceRequest.getId());
        response.setUnit(unitMapper.toResponse(maintenanceRequest.getUnit()));
        response.setIssueType(maintenanceRequest.getIssueType());
        response.setDescription(maintenanceRequest.getDescription());
        response.setPriority(maintenanceRequest.getPriority());
        response.setAssignedTo(maintenanceRequest.getAssignedTo());
        response.setStatus(maintenanceRequest.getStatus());
        response.setCreatedAt(maintenanceRequest.getCreatedAt());
        response.setUpdatedAt(maintenanceRequest.getUpdatedAt());
        response.setCost(maintenanceRequest.getCost());

        return response;
    }

    public void updateEntity(MaintenanceRequestRequest request, MaintenanceRequest maintenanceRequest, Unit unit) {
        if (request == null || maintenanceRequest == null) {
            return;
        }

        maintenanceRequest.setUnit(unit);
        maintenanceRequest.setIssueType(request.getIssueType());
        maintenanceRequest.setDescription(request.getDescription());
        maintenanceRequest.setPriority(request.getPriority());
        maintenanceRequest.setAssignedTo(request.getAssignedTo());
        maintenanceRequest.setStatus(request.getStatus());
        maintenanceRequest.setCost(request.getCost());
    }
}
