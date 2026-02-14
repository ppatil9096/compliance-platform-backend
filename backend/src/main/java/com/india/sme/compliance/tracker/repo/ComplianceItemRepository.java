package com.india.sme.compliance.tracker.repo;

import com.india.sme.compliance.tracker.domain.ComplianceItem;
import com.india.sme.compliance.tracker.domain.ComplianceStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface ComplianceItemRepository extends JpaRepository<ComplianceItem, String> {
    List<ComplianceItem> findByStatus(ComplianceStatus status);
    List<ComplianceItem> findByDueDateBetween(LocalDate from, LocalDate to);
}
