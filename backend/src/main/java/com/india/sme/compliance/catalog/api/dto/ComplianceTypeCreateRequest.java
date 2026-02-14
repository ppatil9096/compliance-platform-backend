package com.india.sme.compliance.catalog.api.dto;

import com.india.sme.compliance.catalog.domain.Frequency;
import jakarta.validation.constraints.*;

public record ComplianceTypeCreateRequest(
        @NotBlank @Size(max = 120) String name,
        @NotNull Frequency frequency,
        boolean enabled,
        @Min(1) @Max(5) int severity,
        @Min(0) @Max(365) int remindDays1,
        @Min(0) @Max(365) int remindDays2,
        @Min(0) @Max(365) int remindDays3
) {}
