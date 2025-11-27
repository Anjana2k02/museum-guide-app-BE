package com.property.management.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "file_documents")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class FileDocument {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String fileName;

    @Column(nullable = false)
    private String fileUrl;

    private String contentType;

    private Long size;

    @Column(nullable = false)
    private LocalDateTime uploadDate;

    private String category;

    @PrePersist
    protected void onCreate() {
        uploadDate = LocalDateTime.now();
    }
}
