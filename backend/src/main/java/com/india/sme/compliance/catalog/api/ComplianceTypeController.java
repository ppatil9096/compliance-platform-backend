package com.india.sme.compliance.catalog.api;

import com.india.sme.compliance.catalog.api.dto.*;
import com.india.sme.compliance.catalog.service.ComplianceTypeService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/catalog/compliance-types")
@RequiredArgsConstructor
public class ComplianceTypeController {

    private final ComplianceTypeService service;

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ComplianceTypeResponse create(@Valid @RequestBody ComplianceTypeCreateRequest req, Authentication auth) {
        return service.create(req, auth);
    }

    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN','OWNER','REVIEWER','AUDITOR')")
    public List<ComplianceTypeResponse> list() {
        return service.list();
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN','OWNER','REVIEWER','AUDITOR')")
    public ComplianceTypeResponse get(@PathVariable String id) {
        return service.get(id);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ComplianceTypeResponse update(@PathVariable String id, @Valid @RequestBody ComplianceTypeUpdateRequest req, Authentication auth) {
        return service.update(id, req, auth);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public void delete(@PathVariable String id, Authentication auth) {
        service.delete(id, auth);
    }
}
