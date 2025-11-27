package com.property.management.mapper;

import com.property.management.dto.PaymentRequest;
import com.property.management.dto.PaymentResponse;
import com.property.management.entity.Lease;
import com.property.management.entity.Payment;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class PaymentMapper {

    private final LeaseMapper leaseMapper;

    public Payment toEntity(PaymentRequest request, Lease lease) {
        if (request == null) {
            return null;
        }

        Payment payment = new Payment();
        payment.setLease(lease);
        payment.setAmount(request.getAmount());
        payment.setPaymentDate(request.getPaymentDate());
        payment.setPaymentStatus(request.getPaymentStatus());
        payment.setReference(request.getReference());

        return payment;
    }

    public PaymentResponse toResponse(Payment payment) {
        if (payment == null) {
            return null;
        }

        PaymentResponse response = new PaymentResponse();
        response.setId(payment.getId());
        response.setLease(leaseMapper.toResponse(payment.getLease()));
        response.setAmount(payment.getAmount());
        response.setPaymentDate(payment.getPaymentDate());
        response.setPaymentStatus(payment.getPaymentStatus());
        response.setReference(payment.getReference());

        return response;
    }

    public void updateEntity(PaymentRequest request, Payment payment, Lease lease) {
        if (request == null || payment == null) {
            return;
        }

        payment.setLease(lease);
        payment.setAmount(request.getAmount());
        payment.setPaymentDate(request.getPaymentDate());
        payment.setPaymentStatus(request.getPaymentStatus());
        payment.setReference(request.getReference());
    }
}
