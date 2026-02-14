package com.india.sme.compliance.documents.service;

import com.india.sme.compliance.audit.service.AuditService;
import com.india.sme.compliance.documents.domain.Document;
import com.india.sme.compliance.documents.repo.DocumentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class DocumentService {

    private final DocumentRepository repo;
    private final DocumentStore store;
    private final AuditService audit;

    @Transactional
    public Document upload(String complianceItemId, MultipartFile file, Authentication auth) {
        var stored = store.save(complianceItemId, file);
        Document doc = Document.builder()
                .id(UUID.randomUUID().toString())
                .complianceItemId(complianceItemId)
                .fileName(file.getOriginalFilename() == null ? "file" : file.getOriginalFilename())
                .contentType(file.getContentType() == null ? "application/octet-stream" : file.getContentType())
                .sizeBytes(stored.sizeBytes())
                .storagePath(stored.storagePath())
                .uploadedAt(Instant.now())
                .uploadedBy(auth.getName())
                .build();
        repo.save(doc);
        audit.record(auth.getName(), "UPLOAD", "Document", doc.getId(), "item=" + complianceItemId);
        return doc;
    }

    @Transactional(readOnly = true)
    public List<Document> list(String complianceItemId) {
        return repo.findByComplianceItemId(complianceItemId);
    }

    @Transactional(readOnly = true)
    public Document get(String id) {
        return repo.findById(id).orElseThrow(() -> new jakarta.persistence.EntityNotFoundException("Document not found: " + id));
    }
}
