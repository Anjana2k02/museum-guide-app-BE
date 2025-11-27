package com.property.management.mapper;

import com.property.management.dto.OwnerRequest;
import com.property.management.dto.OwnerResponse;
import com.property.management.entity.Owner;
import org.springframework.stereotype.Component;

@Component
public class OwnerMapper {

    public Owner toEntity(OwnerRequest request) {
        if (request == null) {
            return null;
        }

        Owner owner = new Owner();
        owner.setFirstName(request.getFirstName());
        owner.setLastName(request.getLastName());
        owner.setEmail(request.getEmail());
        owner.setPhoneNumber(request.getPhoneNumber());
        owner.setAddress(request.getAddress());

        return owner;
    }

    public OwnerResponse toResponse(Owner owner) {
        if (owner == null) {
            return null;
        }

        OwnerResponse response = new OwnerResponse();
        response.setId(owner.getId());
        response.setFirstName(owner.getFirstName());
        response.setLastName(owner.getLastName());
        response.setEmail(owner.getEmail());
        response.setPhoneNumber(owner.getPhoneNumber());
        response.setAddress(owner.getAddress());

        return response;
    }

    public void updateEntity(OwnerRequest request, Owner owner) {
        if (request == null || owner == null) {
            return;
        }

        owner.setFirstName(request.getFirstName());
        owner.setLastName(request.getLastName());
        owner.setEmail(request.getEmail());
        owner.setPhoneNumber(request.getPhoneNumber());
        owner.setAddress(request.getAddress());
    }
}
