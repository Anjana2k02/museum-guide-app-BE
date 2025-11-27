package com.property.management.controller;

import com.property.management.dto.LeaseRequest;
import com.property.management.dto.LeaseResponse;
import com.property.management.service.LeaseService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/leases")
@RequiredArgsConstructor
public class LeaseController {

    private final LeaseService leaseService;

    @GetMapping
    public ResponseEntity<Page<LeaseResponse>> getAllLeases(
            @RequestParam(required = false) String search,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {

        Pageable pageable = PageRequest.of(page, size);
        Page<LeaseResponse> leases = leaseService.getAllLeases(search, pageable);
        return ResponseEntity.ok(leases);
    }

    @GetMapping("/{id}")
    public ResponseEntity<LeaseResponse> getLeaseById(@PathVariable Long id) {
        LeaseResponse lease = leaseService.getLeaseById(id);
        return ResponseEntity.ok(lease);
    }

    @PostMapping
    public ResponseEntity<LeaseResponse> createLease(@Valid @RequestBody LeaseRequest request) {
        LeaseResponse lease = leaseService.createLease(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(lease);
    }

    @PutMapping("/{id}")
    public ResponseEntity<LeaseResponse> updateLease(
            @PathVariable Long id,
            @Valid @RequestBody LeaseRequest request) {
        LeaseResponse lease = leaseService.updateLease(id, request);
        return ResponseEntity.ok(lease);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteLease(@PathVariable Long id) {
        leaseService.deleteLease(id);
        return ResponseEntity.noContent().build();
    }
}
