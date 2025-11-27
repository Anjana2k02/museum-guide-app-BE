package com.property.management.service;

import com.property.management.dto.PaymentRequest;
import com.property.management.dto.PaymentResponse;
import com.property.management.entity.Lease;
import com.property.management.entity.Payment;
import com.property.management.mapper.PaymentMapper;
import com.property.management.repository.LeaseRepository;
import com.property.management.repository.PaymentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional
public class PaymentService {

    private final PaymentRepository paymentRepository;
    private final LeaseRepository leaseRepository;
    private final PaymentMapper paymentMapper;

    public Page<PaymentResponse> getAllPayments(String search, Pageable pageable) {
        Page<Payment> payments;
        if (search != null && !search.trim().isEmpty()) {
            payments = paymentRepository.findByPaymentStatusContainingIgnoreCaseOrReferenceContainingIgnoreCase(
                    search, search, pageable);
        } else {
            payments = paymentRepository.findAll(pageable);
        }
        return payments.map(paymentMapper::toResponse);
    }

    public PaymentResponse getPaymentById(Long id) {
        Payment payment = paymentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Payment not found with id: " + id));
        return paymentMapper.toResponse(payment);
    }

    public PaymentResponse createPayment(PaymentRequest request) {
        Lease lease = leaseRepository.findById(request.getLeaseId())
                .orElseThrow(() -> new RuntimeException("Lease not found with id: " + request.getLeaseId()));

        Payment payment = paymentMapper.toEntity(request, lease);
        Payment savedPayment = paymentRepository.save(payment);
        return paymentMapper.toResponse(savedPayment);
    }

    public PaymentResponse updatePayment(Long id, PaymentRequest request) {
        Payment payment = paymentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Payment not found with id: " + id));

        Lease lease = leaseRepository.findById(request.getLeaseId())
                .orElseThrow(() -> new RuntimeException("Lease not found with id: " + request.getLeaseId()));

        paymentMapper.updateEntity(request, payment, lease);
        Payment updatedPayment = paymentRepository.save(payment);
        return paymentMapper.toResponse(updatedPayment);
    }

    public void deletePayment(Long id) {
        if (!paymentRepository.existsById(id)) {
            throw new RuntimeException("Payment not found with id: " + id);
        }
        paymentRepository.deleteById(id);
    }
}
