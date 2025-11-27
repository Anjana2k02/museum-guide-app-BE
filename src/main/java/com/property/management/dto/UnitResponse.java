package com.property.management.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UnitResponse {
    private Long id;
    private String unitNumber;
    private Long propertyId;
    private BigDecimal size;
    private Integer floor;
    private String status;
    private BigDecimal rent;
    private List<FileDocumentResponse> photos;
}
