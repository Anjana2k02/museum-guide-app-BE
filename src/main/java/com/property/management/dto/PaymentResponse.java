package com.property.management.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PaymentResponse {
    private Long id;
    private LeaseResponse lease;
    private BigDecimal amount;
    private LocalDate paymentDate;
    private String paymentStatus;
    private String reference;
}
