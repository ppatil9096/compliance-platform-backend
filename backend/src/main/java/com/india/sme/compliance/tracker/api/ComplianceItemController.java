package com.india.sme.compliance.tracker.api;

import com.india.sme.compliance.tracker.api.dto.*;
import com.india.sme.compliance.tracker.service.ComplianceItemService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tracker/items")
@RequiredArgsConstructor
public class ComplianceItemController {

    private final ComplianceItemService service;

    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN','OWNER')")
    public ComplianceItemResponse create(@Valid @RequestBody ComplianceItemCreateRequest req, Authentication auth) {
        return service.create(req, auth);
    }

    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN','OWNER','REVIEWER','AUDITOR')")
    public List<ComplianceItemResponse> list() {
        return service.list();
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN','OWNER','REVIEWER','AUDITOR')")
    public ComplianceItemResponse get(@PathVariable String id) {
        return service.get(id);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN','OWNER','REVIEWER')")
    public ComplianceItemResponse update(@PathVariable String id, @Valid @RequestBody ComplianceItemUpdateRequest req, Authentication auth) {
        return service.update(id, req, auth);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public void delete(@PathVariable String id, Authentication auth) {
        service.delete(id, auth);
    }
}
