package com.quickhealthhub.model;

import jakarta.persistence.*;
import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@Entity
@Table(name = "users")
public class User {
    @Id
    @GeneratedValue
    private UUID id;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(nullable = false)
    private String password;

    @Column(nullable = false, name = "full_name")
    private String fullName;

    private String phone;

    @Column(nullable = false)
    private String roles; // Comma-separated roles

    @Column(name = "created_at")
    private Date createdAt;

    public List<Role> getRoleList() {
        if (roles == null || roles.isEmpty()) return List.of();
        return Arrays.stream(roles.split(","))
                .map(String::trim)
                .map(Role::valueOf)
                .collect(Collectors.toList());
    }

    // Getters and setters
}

