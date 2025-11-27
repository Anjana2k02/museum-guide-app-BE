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
public class UnitRequest {
    @NotBlank(message = "Unit number is required")
    private String unitNumber;

    @NotNull(message = "Property ID is required")
    private Long propertyId;

    private BigDecimal size;
    private Integer floor;
    private String status;
    private BigDecimal rent;
}
