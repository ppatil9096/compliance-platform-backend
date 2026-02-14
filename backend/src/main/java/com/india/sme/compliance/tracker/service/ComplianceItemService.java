package com.india.sme.compliance.tracker.service;

import com.india.sme.compliance.audit.service.AuditService;
import com.india.sme.compliance.tracker.api.dto.*;
import com.india.sme.compliance.tracker.domain.ComplianceItem;
import com.india.sme.compliance.tracker.domain.ComplianceStatus;
import com.india.sme.compliance.tracker.repo.ComplianceItemRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ComplianceItemService {

    private final ComplianceItemRepository repo;
    private final AuditService audit;

    @Transactional
    public ComplianceItemResponse create(ComplianceItemCreateRequest req, Authentication auth) {
        ComplianceItem item = ComplianceItem.builder()
                .id(UUID.randomUUID().toString())
                .complianceTypeId(req.complianceTypeId())
                .title(req.title())
                .notes(req.notes())
                .dueDate(req.dueDate())
                .status(ComplianceStatus.ASSIGNED)
                .owner(req.owner())
                .reviewer(req.reviewer())
                .createdAt(Instant.now())
                .build();
        repo.save(item);
        audit.record(auth.getName(), "CREATE", "ComplianceItem", item.getId(), "title=" + item.getTitle());
        return toResp(item);
    }

    @Transactional(readOnly = true)
    public List<ComplianceItemResponse> list() {
        return repo.findAll().stream().map(this::toResp).toList();
    }

    @Transactional(readOnly = true)
    public ComplianceItemResponse get(String id) {
        return repo.findById(id).map(this::toResp)
                .orElseThrow(() -> new EntityNotFoundException("ComplianceItem not found: " + id));
    }

    @Transactional
    public ComplianceItemResponse update(String id, ComplianceItemUpdateRequest req, Authentication auth) {
        ComplianceItem item = repo.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("ComplianceItem not found: " + id));

        if (req.title() != null) item.setTitle(req.title());
        if (req.notes() != null) item.setNotes(req.notes());
        if (req.dueDate() != null) item.setDueDate(req.dueDate());
        if (req.status() != null) item.setStatus(req.status());
        if (req.owner() != null) item.setOwner(req.owner());
        if (req.reviewer() != null) item.setReviewer(req.reviewer());
        item.setUpdatedAt(Instant.now());

        repo.save(item);
        audit.record(auth.getName(), "UPDATE", "ComplianceItem", item.getId(), "status=" + item.getStatus());
        return toResp(item);
    }

    @Transactional
    public void delete(String id, Authentication auth) {
        if (!repo.existsById(id)) throw new EntityNotFoundException("ComplianceItem not found: " + id);
        repo.deleteById(id);
        audit.record(auth.getName(), "DELETE", "ComplianceItem", id, null);
    }

    private ComplianceItemResponse toResp(ComplianceItem i) {
        return new ComplianceItemResponse(i.getId(), i.getComplianceTypeId(), i.getTitle(), i.getNotes(),
                i.getDueDate(), i.getStatus(), i.getOwner(), i.getReviewer(), i.getCreatedAt(), i.getUpdatedAt());
    }
}
