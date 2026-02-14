package com.india.sme.compliance.catalog.service;

import com.india.sme.compliance.audit.service.AuditService;
import com.india.sme.compliance.catalog.api.dto.*;
import com.india.sme.compliance.catalog.domain.ComplianceType;
import com.india.sme.compliance.catalog.repo.ComplianceTypeRepository;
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
public class ComplianceTypeService {

    private final ComplianceTypeRepository repo;
    private final AuditService audit;

    @Transactional
    public ComplianceTypeResponse create(ComplianceTypeCreateRequest req, Authentication auth) {
        ComplianceType t = ComplianceType.builder()
                .id(UUID.randomUUID().toString())
                .name(req.name())
                .frequency(req.frequency())
                .enabled(req.enabled())
                .severity(req.severity())
                .remindDays1(req.remindDays1())
                .remindDays2(req.remindDays2())
                .remindDays3(req.remindDays3())
                .createdAt(Instant.now())
                .build();
        repo.save(t);
        audit.record(auth.getName(), "CREATE", "ComplianceType", t.getId(), "name=" + t.getName());
        return toResp(t);
    }

    @Transactional(readOnly = true)
    public List<ComplianceTypeResponse> list() {
        return repo.findAll().stream().map(this::toResp).toList();
    }

    @Transactional(readOnly = true)
    public ComplianceTypeResponse get(String id) {
        return repo.findById(id).map(this::toResp)
                .orElseThrow(() -> new EntityNotFoundException("ComplianceType not found: " + id));
    }

    @Transactional
    public ComplianceTypeResponse update(String id, ComplianceTypeUpdateRequest req, Authentication auth) {
        ComplianceType t = repo.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("ComplianceType not found: " + id));

        if (req.name() != null) t.setName(req.name());
        if (req.frequency() != null) t.setFrequency(req.frequency());
        if (req.enabled() != null) t.setEnabled(req.enabled());
        if (req.severity() != null) t.setSeverity(req.severity());
        if (req.remindDays1() != null) t.setRemindDays1(req.remindDays1());
        if (req.remindDays2() != null) t.setRemindDays2(req.remindDays2());
        if (req.remindDays3() != null) t.setRemindDays3(req.remindDays3());

        repo.save(t);
        audit.record(auth.getName(), "UPDATE", "ComplianceType", t.getId(), "name=" + t.getName());
        return toResp(t);
    }

    @Transactional
    public void delete(String id, Authentication auth) {
        if (!repo.existsById(id)) throw new EntityNotFoundException("ComplianceType not found: " + id);
        repo.deleteById(id);
        audit.record(auth.getName(), "DELETE", "ComplianceType", id, null);
    }

    private ComplianceTypeResponse toResp(ComplianceType t) {
        return new ComplianceTypeResponse(t.getId(), t.getName(), t.getFrequency(), t.isEnabled(),
                t.getSeverity(), t.getRemindDays1(), t.getRemindDays2(), t.getRemindDays3(), t.getCreatedAt());
    }
}
