package com.quickhealthhub.model;

import jakarta.persistence.*;
import java.util.*;

@Entity
@Table(name = "prescriptions")
public class Prescription {
    @Id
    @GeneratedValue
    private UUID id;

    @Column(name = "user_id", nullable = false)
    private UUID userId;

    @Column(nullable = false)
    private String medication;

    private String dosage;
    private String instructions;

    @Column(name = "issued_at", nullable = false)
    private Date issuedAt;

    @Column(name = "expires_at")
    private Date expiresAt;

    // Getters and setters
}

