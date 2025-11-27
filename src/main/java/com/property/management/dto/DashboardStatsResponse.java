package com.property.management.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DashboardStatsResponse {
    private Long totalProperties;
    private Long totalUnits;
    private Long totalTenants;
    private Long totalLeases;
    private Long activeLeases;
    private Long totalMaintenanceRequests;
    private Long openMaintenanceRequests;
    private BigDecimal totalRevenue;
    private BigDecimal pendingPayments;
}
