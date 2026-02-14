package com.india.sme.compliance.tracker.api.dto;

import jakarta.validation.constraints.*;

import java.time.LocalDate;

public record ComplianceItemCreateRequest(
        @NotBlank String complianceTypeId,
        @NotBlank @Size(max = 120) String title,
        @Size(max = 2000) String notes,
        @NotNull LocalDate dueDate,
        String owner,
        String reviewer
) {}
