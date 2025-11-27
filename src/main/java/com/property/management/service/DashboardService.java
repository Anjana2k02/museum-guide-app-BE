package com.property.management.service;

import com.property.management.dto.DashboardStatsResponse;
import com.property.management.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class DashboardService {

    private final PropertyRepository propertyRepository;
    private final UnitRepository unitRepository;
    private final TenantRepository tenantRepository;
    private final LeaseRepository leaseRepository;
    private final MaintenanceRequestRepository maintenanceRequestRepository;
    private final PaymentRepository paymentRepository;

    public DashboardStatsResponse getDashboardStats() {
        DashboardStatsResponse stats = new DashboardStatsResponse();

        stats.setTotalProperties(propertyRepository.count());
        stats.setTotalUnits(unitRepository.count());
        stats.setTotalTenants(tenantRepository.count());
        stats.setTotalLeases(leaseRepository.count());

        long activeLeases = leaseRepository.findAll().stream()
                .filter(lease -> "Active".equalsIgnoreCase(lease.getStatus()))
                .count();
        stats.setActiveLeases(activeLeases);

        stats.setTotalMaintenanceRequests(maintenanceRequestRepository.count());

        long openMaintenanceRequests = maintenanceRequestRepository.findAll().stream()
                .filter(mr -> "Open".equalsIgnoreCase(mr.getStatus()) || "Pending".equalsIgnoreCase(mr.getStatus()))
                .count();
        stats.setOpenMaintenanceRequests(openMaintenanceRequests);

        BigDecimal totalRevenue = paymentRepository.findAll().stream()
                .filter(payment -> "Completed".equalsIgnoreCase(payment.getPaymentStatus()) ||
                                 "Paid".equalsIgnoreCase(payment.getPaymentStatus()))
                .map(payment -> payment.getAmount())
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        stats.setTotalRevenue(totalRevenue);

        BigDecimal pendingPayments = paymentRepository.findAll().stream()
                .filter(payment -> "Pending".equalsIgnoreCase(payment.getPaymentStatus()))
                .map(payment -> payment.getAmount())
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        stats.setPendingPayments(pendingPayments);

        return stats;
    }
}
