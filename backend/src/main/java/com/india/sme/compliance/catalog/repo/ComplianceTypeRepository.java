package com.india.sme.compliance.catalog.repo;

import com.india.sme.compliance.catalog.domain.ComplianceType;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ComplianceTypeRepository extends JpaRepository<ComplianceType, String> {
}
