package com.india.sme.compliance.audit.service;

import com.india.sme.compliance.audit.domain.AuditEvent;
import com.india.sme.compliance.audit.repo.AuditEventRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class AuditService {

    private final AuditEventRepository repo;

    public void record(String actor, String action, String entityType, String entityId, String details) {
        AuditEvent e = AuditEvent.builder()
                .id(UUID.randomUUID().toString())
                .actor(actor)
                .action(action)
                .entityType(entityType)
                .entityId(entityId)
                .details(details)
                .createdAt(Instant.now())
                .build();
        repo.save(e);
    }
}
