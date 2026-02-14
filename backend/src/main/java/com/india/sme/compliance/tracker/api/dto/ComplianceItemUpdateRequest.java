package com.india.sme.compliance.tracker.api.dto;

import com.india.sme.compliance.tracker.domain.ComplianceStatus;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

public record ComplianceItemUpdateRequest(
        @Size(max = 120) String title,
        @Size(max = 2000) String notes,
        LocalDate dueDate,
        ComplianceStatus status,
        String owner,
        String reviewer
) {}
