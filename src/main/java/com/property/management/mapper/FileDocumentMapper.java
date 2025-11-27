package com.property.management.mapper;

import com.property.management.dto.FileDocumentResponse;
import com.property.management.entity.FileDocument;
import org.springframework.stereotype.Component;

@Component
public class FileDocumentMapper {

    public FileDocumentResponse toResponse(FileDocument fileDocument) {
        if (fileDocument == null) {
            return null;
        }

        FileDocumentResponse response = new FileDocumentResponse();
        response.setId(fileDocument.getId());
        response.setFileName(fileDocument.getFileName());
        response.setFileUrl(fileDocument.getFileUrl());
        response.setContentType(fileDocument.getContentType());
        response.setSize(fileDocument.getSize());
        response.setUploadDate(fileDocument.getUploadDate());
        response.setCategory(fileDocument.getCategory());

        return response;
    }
}
