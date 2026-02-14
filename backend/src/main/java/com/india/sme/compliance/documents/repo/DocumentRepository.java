package com.india.sme.compliance.documents.repo;

import com.india.sme.compliance.documents.domain.Document;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface DocumentRepository extends JpaRepository<Document, String> {
    List<Document> findByComplianceItemId(String complianceItemId);
}
