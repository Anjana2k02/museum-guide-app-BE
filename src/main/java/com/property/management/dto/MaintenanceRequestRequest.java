package com.property.management.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class MaintenanceRequestRequest {
    @NotNull(message = "Unit ID is required")
    private Long unitId;

    @NotBlank(message = "Issue type is required")
    private String issueType;

    private String description;
    private String priority;
    private String assignedTo;
    private String status;
    private BigDecimal cost;
}
