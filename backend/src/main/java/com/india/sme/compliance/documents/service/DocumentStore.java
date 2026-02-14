package com.india.sme.compliance.documents.service;

import org.springframework.web.multipart.MultipartFile;

import java.io.InputStream;

public interface DocumentStore {
    StoredObject save(String complianceItemId, MultipartFile file);
    InputStream open(String storagePath);
    record StoredObject(String storagePath, long sizeBytes) {}
}
