package com.quickhealthhub.dto;

import jakarta.validation.constraints.NotBlank;

public class ProfileUpdate {
    @NotBlank
    private String fullName;
    private String phone;

    // Getters and setters
    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
}

