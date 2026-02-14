package com.india.sme.compliance.iam.api.dto;

public record LoginResponse(
        String accessToken,
        String tokenType
) {}
