package com.property.management.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PropertyResponse {
    private Long id;
    private String propertyName;
    private String address;
    private OwnerResponse owner;
    private String type;
    private String status;
    private List<UnitResponse> units;
    private List<FileDocumentResponse> documents;
}
