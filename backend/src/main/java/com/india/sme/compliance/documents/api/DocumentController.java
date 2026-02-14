package com.india.sme.compliance.documents.api;

import com.india.sme.compliance.documents.domain.Document;
import com.india.sme.compliance.documents.service.DocumentService;
import com.india.sme.compliance.documents.service.DocumentStore;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.InputStream;
import java.util.List;

@RestController
@RequestMapping("/api/documents")
@RequiredArgsConstructor
public class DocumentController {

    private final DocumentService service;
    private final DocumentStore store;

    @PostMapping("/upload")
    @PreAuthorize("hasAnyRole('ADMIN','OWNER','REVIEWER')")
    public Document upload(@RequestParam String complianceItemId,
                           @RequestParam MultipartFile file,
                           Authentication auth) {
        return service.upload(complianceItemId, file, auth);
    }

    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN','OWNER','REVIEWER','AUDITOR')")
    public List<Document> list(@RequestParam String complianceItemId) {
        return service.list(complianceItemId);
    }

    @GetMapping("/{id}/download")
    @PreAuthorize("hasAnyRole('ADMIN','OWNER','REVIEWER','AUDITOR')")
    public void download(@PathVariable String id, HttpServletResponse resp) {
        Document doc = service.get(id);
        resp.setHeader(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + doc.getFileName() + "\"");
        resp.setContentType(doc.getContentType());
        resp.setHeader(HttpHeaders.CONTENT_LENGTH, String.valueOf(doc.getSizeBytes()));
        try (InputStream in = store.open(doc.getStoragePath())) {
            in.transferTo(resp.getOutputStream());
        } catch (Exception e) {
            throw new IllegalStateException("Download failed", e);
        }
    }
}
