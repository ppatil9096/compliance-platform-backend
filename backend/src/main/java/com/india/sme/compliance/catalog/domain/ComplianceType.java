package com.india.sme.compliance.catalog.domain;

import jakarta.persistence.*;
import lombok.*;

import java.time.Instant;

@Entity
@Table(name = "compliance_type")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class ComplianceType {

    @Id
    @Column(length = 36)
    private String id;

    @Column(nullable = false, length = 120)
    private String name;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private Frequency frequency;

    @Column(nullable = false)
    private boolean enabled;

    @Column(nullable = false)
    private int severity; // 1..5

    @Column(nullable = false)
    private int remindDays1;

    @Column(nullable = false)
    private int remindDays2;

    @Column(nullable = false)
    private int remindDays3;

    @Column(nullable = false)
    private Instant createdAt;
}
