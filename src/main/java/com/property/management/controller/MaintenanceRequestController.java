package com.property.management.controller;

import com.property.management.dto.MaintenanceRequestRequest;
import com.property.management.dto.MaintenanceRequestResponse;
import com.property.management.service.MaintenanceRequestService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/maintenance-requests")
@RequiredArgsConstructor
public class MaintenanceRequestController {

    private final MaintenanceRequestService maintenanceRequestService;

    @GetMapping
    public ResponseEntity<Page<MaintenanceRequestResponse>> getAllMaintenanceRequests(
            @RequestParam(required = false) String search,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {

        Pageable pageable = PageRequest.of(page, size);
        Page<MaintenanceRequestResponse> maintenanceRequests =
                maintenanceRequestService.getAllMaintenanceRequests(search, pageable);
        return ResponseEntity.ok(maintenanceRequests);
    }

    @GetMapping("/{id}")
    public ResponseEntity<MaintenanceRequestResponse> getMaintenanceRequestById(@PathVariable Long id) {
        MaintenanceRequestResponse maintenanceRequest = maintenanceRequestService.getMaintenanceRequestById(id);
        return ResponseEntity.ok(maintenanceRequest);
    }

    @PostMapping
    public ResponseEntity<MaintenanceRequestResponse> createMaintenanceRequest(
            @Valid @RequestBody MaintenanceRequestRequest request) {
        MaintenanceRequestResponse maintenanceRequest = maintenanceRequestService.createMaintenanceRequest(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(maintenanceRequest);
    }

    @PutMapping("/{id}")
    public ResponseEntity<MaintenanceRequestResponse> updateMaintenanceRequest(
            @PathVariable Long id,
            @Valid @RequestBody MaintenanceRequestRequest request) {
        MaintenanceRequestResponse maintenanceRequest =
                maintenanceRequestService.updateMaintenanceRequest(id, request);
        return ResponseEntity.ok(maintenanceRequest);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMaintenanceRequest(@PathVariable Long id) {
        maintenanceRequestService.deleteMaintenanceRequest(id);
        return ResponseEntity.noContent().build();
    }
}
