package com.india.sme.compliance.audit.api;

import com.india.sme.compliance.audit.domain.AuditEvent;
import com.india.sme.compliance.audit.repo.AuditEventRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/audit")
@RequiredArgsConstructor
public class AuditController {

    private final AuditEventRepository repo;

    @GetMapping("/events")
    @PreAuthorize("hasAnyRole('ADMIN','AUDITOR')")
    public Page<AuditEvent> list(Pageable pageable) {
        return repo.findAll(pageable);
    }
}
