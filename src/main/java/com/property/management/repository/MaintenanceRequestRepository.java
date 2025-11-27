package com.property.management.repository;

import com.property.management.entity.MaintenanceRequest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MaintenanceRequestRepository extends JpaRepository<MaintenanceRequest, Long> {
    Page<MaintenanceRequest> findByIssueTypeContainingIgnoreCaseOrStatusContainingIgnoreCaseOrPriorityContainingIgnoreCase(
            String issueType, String status, String priority, Pageable pageable);
}
