package com.india.sme.compliance.tracker.api.dto;

import com.india.sme.compliance.tracker.domain.ComplianceStatus;

import java.time.Instant;
import java.time.LocalDate;

public record ComplianceItemResponse(
        String id,
        String complianceTypeId,
        String title,
        String notes,
        LocalDate dueDate,
        ComplianceStatus status,
        String owner,
        String reviewer,
        Instant createdAt,
        Instant updatedAt
) {}
