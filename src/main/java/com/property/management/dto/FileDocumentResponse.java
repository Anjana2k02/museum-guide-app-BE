package com.property.management.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class FileDocumentResponse {
    private Long id;
    private String fileName;
    private String fileUrl;
    private String contentType;
    private Long size;
    private LocalDateTime uploadDate;
    private String category;
}
