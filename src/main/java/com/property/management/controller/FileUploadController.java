package com.property.management.controller;

import com.property.management.dto.FileDocumentResponse;
import com.property.management.entity.FileDocument;
import com.property.management.entity.Property;
import com.property.management.entity.Unit;
import com.property.management.mapper.FileDocumentMapper;
import com.property.management.repository.PropertyRepository;
import com.property.management.repository.UnitRepository;
import com.property.management.service.FileStorageService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class FileUploadController {

    private final FileStorageService fileStorageService;
    private final FileDocumentMapper fileDocumentMapper;
    private final PropertyRepository propertyRepository;
    private final UnitRepository unitRepository;

    @PostMapping("/properties/{id}/documents")
    public ResponseEntity<FileDocumentResponse> uploadPropertyDocument(
            @PathVariable Long id,
            @RequestParam("file") MultipartFile file,
            @RequestParam(required = false, defaultValue = "document") String category) {

        Property property = propertyRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Property not found with id: " + id));

        FileDocument fileDocument = fileStorageService.storeFile(file, category);
        property.getDocuments().add(fileDocument);
        propertyRepository.save(property);

        return ResponseEntity.status(HttpStatus.CREATED).body(fileDocumentMapper.toResponse(fileDocument));
    }

    @PostMapping("/units/{id}/photos")
    public ResponseEntity<FileDocumentResponse> uploadUnitPhoto(
            @PathVariable Long id,
            @RequestParam("file") MultipartFile file,
            @RequestParam(required = false, defaultValue = "photo") String category) {

        Unit unit = unitRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Unit not found with id: " + id));

        FileDocument fileDocument = fileStorageService.storeFile(file, category);
        unit.getPhotos().add(fileDocument);
        unitRepository.save(unit);

        return ResponseEntity.status(HttpStatus.CREATED).body(fileDocumentMapper.toResponse(fileDocument));
    }

    @DeleteMapping("/files/{id}")
    public ResponseEntity<Void> deleteFile(@PathVariable Long id) {
        fileStorageService.deleteFile(id);
        return ResponseEntity.noContent().build();
    }
}
