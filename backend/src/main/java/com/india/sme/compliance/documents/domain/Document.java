package com.india.sme.compliance.documents.domain;

import jakarta.persistence.*;
import lombok.*;

import java.time.Instant;

@Entity
@Table(name = "document")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Document {

    @Id
    @Column(length = 36)
    private String id;

    @Column(nullable = false, length = 36)
    private String complianceItemId;

    @Column(nullable = false, length = 200)
    private String fileName;

    @Column(nullable = false, length = 80)
    private String contentType;

    @Column(nullable = false)
    private long sizeBytes;

    @Column(nullable = false, length = 400)
    private String storagePath;

    @Column(nullable = false)
    private Instant uploadedAt;

    @Column(nullable = false, length = 80)
    private String uploadedBy;
}
