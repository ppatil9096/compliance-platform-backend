package com.india.sme.compliance.reminders.domain;

import jakarta.persistence.*;
import lombok.*;

import java.time.Instant;

@Entity
@Table(name = "notification")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Notification {

    @Id
    @Column(length = 36)
    private String id;

    @Column(nullable = false, length = 80)
    private String username;

    @Column(nullable = false, length = 220)
    private String message;

    @Column(nullable = false)
    private boolean read;

    @Column(nullable = false)
    private Instant createdAt;
}
