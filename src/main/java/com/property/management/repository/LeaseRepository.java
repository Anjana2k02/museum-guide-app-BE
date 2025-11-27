package com.property.management.repository;

import com.property.management.entity.Lease;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface LeaseRepository extends JpaRepository<Lease, Long> {
    Page<Lease> findByStatusContainingIgnoreCase(String status, Pageable pageable);

    @Query("SELECT l FROM Lease l WHERE l.unit.id = :unitId AND l.status = 'Active' " +
           "AND ((l.startDate <= :endDate AND l.endDate >= :startDate))")
    List<Lease> findOverlappingLeases(@Param("unitId") Long unitId,
                                       @Param("startDate") LocalDate startDate,
                                       @Param("endDate") LocalDate endDate);
}
