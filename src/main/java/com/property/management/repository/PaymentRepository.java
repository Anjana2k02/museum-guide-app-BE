package com.property.management.repository;

import com.property.management.entity.Payment;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PaymentRepository extends JpaRepository<Payment, Long> {
    Page<Payment> findByPaymentStatusContainingIgnoreCaseOrReferenceContainingIgnoreCase(
            String paymentStatus, String reference, Pageable pageable);
}
