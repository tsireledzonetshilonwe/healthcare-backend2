package com.quickhealthhub.model;

import jakarta.persistence.*;
import java.util.*;

@Entity
@Table(name = "appointments")
public class Appointment {
    @Id
    @GeneratedValue
    private UUID id;

    @Column(name = "user_id", nullable = false)
    private UUID userId;

    @Column(nullable = false)
    private String doctor;

    private String specialty;

    @Column(name = "start_time", nullable = false)
    private Date startTime;

    @Column(name = "end_time")
    private Date endTime;

    private String reason;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private Status status;

    public enum Status {
        SCHEDULED, CONFIRMED, CANCELLED, COMPLETED
    }

    // Getters and setters
}

