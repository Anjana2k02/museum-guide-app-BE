package com.property.management.repository;

import com.property.management.entity.Property;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PropertyRepository extends JpaRepository<Property, Long> {
    Page<Property> findByPropertyNameContainingIgnoreCaseOrAddressContainingIgnoreCase(
            String propertyName, String address, Pageable pageable);
}
