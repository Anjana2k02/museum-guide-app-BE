package com.property.management.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PropertyRequest {
    @NotBlank(message = "Property name is required")
    private String propertyName;

    @NotBlank(message = "Address is required")
    private String address;

    @NotNull(message = "Owner ID is required")
    private Long ownerId;

    private String type;
    private String status;
}
