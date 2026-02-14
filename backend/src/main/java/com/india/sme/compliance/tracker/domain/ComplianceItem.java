package com.india.sme.compliance.tracker.domain;

import jakarta.persistence.*;
import lombok.*;

import java.time.Instant;
import java.time.LocalDate;

@Entity
@Table(name = "compliance_item")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class ComplianceItem {

    @Id
    @Column(length = 36)
    private String id;

    @Column(nullable = false, length = 36)
    private String complianceTypeId;

    @Column(nullable = false, length = 120)
    private String title;

    @Column(length = 2000)
    private String notes;

    @Column(nullable = false)
    private LocalDate dueDate;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private ComplianceStatus status;

    @Column(length = 80)
    private String owner;

    @Column(length = 80)
    private String reviewer;

    @Column(nullable = false)
    private Instant createdAt;

    private Instant updatedAt;
}
