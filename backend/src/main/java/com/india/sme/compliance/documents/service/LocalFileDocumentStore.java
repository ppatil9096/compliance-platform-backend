package com.india.sme.compliance.documents.service;

import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;

import java.io.*;
import java.nio.file.*;

@Component
public class LocalFileDocumentStore implements DocumentStore {

    private final StorageProperties props;

    public LocalFileDocumentStore(StorageProperties props) {
        this.props = props;
    }

    @Override
    public StoredObject save(String complianceItemId, MultipartFile file) {
        try {
            String safeName = StringUtils.cleanPath(file.getOriginalFilename() == null ? "file" : file.getOriginalFilename());
            Path root = Paths.get(props.localRoot()).toAbsolutePath().normalize();
            Path dir = root.resolve(complianceItemId);
            Files.createDirectories(dir);
            Path target = dir.resolve(System.currentTimeMillis() + "-" + safeName);
            try (InputStream in = file.getInputStream()) {
                Files.copy(in, target, StandardCopyOption.REPLACE_EXISTING);
            }
            return new StoredObject(target.toString(), Files.size(target));
        } catch (IOException e) {
            throw new IllegalStateException("Failed to store file", e);
        }
    }

    @Override
    public InputStream open(String storagePath) {
        try {
            return Files.newInputStream(Paths.get(storagePath));
        } catch (IOException e) {
            throw new IllegalArgumentException("File not found", e);
        }
    }
}
