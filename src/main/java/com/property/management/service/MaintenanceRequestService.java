package com.property.management.service;

import com.property.management.dto.MaintenanceRequestRequest;
import com.property.management.dto.MaintenanceRequestResponse;
import com.property.management.entity.MaintenanceRequest;
import com.property.management.entity.Unit;
import com.property.management.mapper.MaintenanceRequestMapper;
import com.property.management.repository.MaintenanceRequestRepository;
import com.property.management.repository.UnitRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional
public class MaintenanceRequestService {

    private final MaintenanceRequestRepository maintenanceRequestRepository;
    private final UnitRepository unitRepository;
    private final MaintenanceRequestMapper maintenanceRequestMapper;

    public Page<MaintenanceRequestResponse> getAllMaintenanceRequests(String search, Pageable pageable) {
        Page<MaintenanceRequest> maintenanceRequests;
        if (search != null && !search.trim().isEmpty()) {
            maintenanceRequests = maintenanceRequestRepository
                    .findByIssueTypeContainingIgnoreCaseOrStatusContainingIgnoreCaseOrPriorityContainingIgnoreCase(
                            search, search, search, pageable);
        } else {
            maintenanceRequests = maintenanceRequestRepository.findAll(pageable);
        }
        return maintenanceRequests.map(maintenanceRequestMapper::toResponse);
    }

    public MaintenanceRequestResponse getMaintenanceRequestById(Long id) {
        MaintenanceRequest maintenanceRequest = maintenanceRequestRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Maintenance request not found with id: " + id));
        return maintenanceRequestMapper.toResponse(maintenanceRequest);
    }

    public MaintenanceRequestResponse createMaintenanceRequest(MaintenanceRequestRequest request) {
        Unit unit = unitRepository.findById(request.getUnitId())
                .orElseThrow(() -> new RuntimeException("Unit not found with id: " + request.getUnitId()));

        MaintenanceRequest maintenanceRequest = maintenanceRequestMapper.toEntity(request, unit);
        MaintenanceRequest savedMaintenanceRequest = maintenanceRequestRepository.save(maintenanceRequest);
        return maintenanceRequestMapper.toResponse(savedMaintenanceRequest);
    }

    public MaintenanceRequestResponse updateMaintenanceRequest(Long id, MaintenanceRequestRequest request) {
        MaintenanceRequest maintenanceRequest = maintenanceRequestRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Maintenance request not found with id: " + id));

        Unit unit = unitRepository.findById(request.getUnitId())
                .orElseThrow(() -> new RuntimeException("Unit not found with id: " + request.getUnitId()));

        maintenanceRequestMapper.updateEntity(request, maintenanceRequest, unit);
        MaintenanceRequest updatedMaintenanceRequest = maintenanceRequestRepository.save(maintenanceRequest);
        return maintenanceRequestMapper.toResponse(updatedMaintenanceRequest);
    }

    public void deleteMaintenanceRequest(Long id) {
        if (!maintenanceRequestRepository.existsById(id)) {
            throw new RuntimeException("Maintenance request not found with id: " + id);
        }
        maintenanceRequestRepository.deleteById(id);
    }
}
