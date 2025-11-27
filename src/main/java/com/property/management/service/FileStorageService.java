package com.property.management.service;

import com.property.management.entity.FileDocument;
import com.property.management.repository.FileDocumentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.time.LocalDateTime;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional
public class FileStorageService {

    @Value("${file.storage.location:./uploads}")
    private String uploadDir;

    private final FileDocumentRepository fileDocumentRepository;

    public FileDocument storeFile(MultipartFile file, String category) {
        try {
            Path uploadPath = Paths.get(uploadDir);
            if (!Files.exists(uploadPath)) {
                Files.createDirectories(uploadPath);
            }

            String originalFilename = file.getOriginalFilename();
            String fileExtension = "";
            if (originalFilename != null && originalFilename.contains(".")) {
                fileExtension = originalFilename.substring(originalFilename.lastIndexOf("."));
            }

            String uniqueFilename = UUID.randomUUID().toString() + fileExtension;
            Path filePath = uploadPath.resolve(uniqueFilename);

            Files.copy(file.getInputStream(), filePath, StandardCopyOption.REPLACE_EXISTING);

            FileDocument fileDocument = new FileDocument();
            fileDocument.setFileName(originalFilename);
            fileDocument.setFileUrl("/uploads/" + uniqueFilename);
            fileDocument.setContentType(file.getContentType());
            fileDocument.setSize(file.getSize());
            fileDocument.setUploadDate(LocalDateTime.now());
            fileDocument.setCategory(category);

            return fileDocumentRepository.save(fileDocument);
        } catch (IOException ex) {
            throw new RuntimeException("Failed to store file: " + file.getOriginalFilename(), ex);
        }
    }

    public void deleteFile(Long fileId) {
        FileDocument fileDocument = fileDocumentRepository.findById(fileId)
                .orElseThrow(() -> new RuntimeException("File not found with id: " + fileId));

        try {
            String filename = fileDocument.getFileUrl().substring(fileDocument.getFileUrl().lastIndexOf("/") + 1);
            Path filePath = Paths.get(uploadDir).resolve(filename);
            Files.deleteIfExists(filePath);
            fileDocumentRepository.delete(fileDocument);
        } catch (IOException ex) {
            throw new RuntimeException("Failed to delete file: " + fileDocument.getFileName(), ex);
        }
    }
}
