package com.india.sme.compliance.catalog.api.dto;

import com.india.sme.compliance.catalog.domain.Frequency;
import jakarta.validation.constraints.*;

public record ComplianceTypeUpdateRequest(
        @Size(max = 120) String name,
        Frequency frequency,
        Boolean enabled,
        Integer severity,
        Integer remindDays1,
        Integer remindDays2,
        Integer remindDays3
) {}
