package com.india.sme.compliance.catalog.api.dto;

import com.india.sme.compliance.catalog.domain.Frequency;

import java.time.Instant;

public record ComplianceTypeResponse(
        String id,
        String name,
        Frequency frequency,
        boolean enabled,
        int severity,
        int remindDays1,
        int remindDays2,
        int remindDays3,
        Instant createdAt
) {}
