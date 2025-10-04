package com.quickhealthhub.controller;

import com.quickhealthhub.dto.PrescriptionDTO;
import com.quickhealthhub.model.Prescription;
import com.quickhealthhub.service.PrescriptionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/prescriptions")
public class PrescriptionController {
    @Autowired
    private PrescriptionService prescriptionService;

    @GetMapping
    public ResponseEntity<List<PrescriptionDTO>> listPrescriptions(@AuthenticationPrincipal com.quickhealthhub.model.User user) {
        List<Prescription> prescriptions = prescriptionService.findByUserId(user.getId());
        List<PrescriptionDTO> dtos = prescriptions.stream().map(this::toDTO).collect(Collectors.toList());
        return ResponseEntity.ok(dtos);
    }

    @PostMapping
    public ResponseEntity<PrescriptionDTO> createPrescription(@AuthenticationPrincipal com.quickhealthhub.model.User user,
                                                             @Valid @RequestBody PrescriptionDTO req) {
        Prescription prescription = new Prescription();
        prescription.setUserId(req.getUserId() != null ? req.getUserId() : user.getId());
        prescription.setMedication(req.getMedication());
        prescription.setDosage(req.getDosage());
        prescription.setInstructions(req.getInstructions());
        prescription.setIssuedAt(java.util.Date.from(req.getIssuedAt()));
        prescription.setExpiresAt(req.getExpiresAt() != null ? java.util.Date.from(req.getExpiresAt()) : null);
        Prescription saved = prescriptionService.save(prescription);
        return ResponseEntity.status(201).body(toDTO(saved));
    }

    @GetMapping("/{id}")
    public ResponseEntity<PrescriptionDTO> getPrescription(@PathVariable UUID id) {
        return prescriptionService.findById(id)
            .map(this::toDTO)
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<PrescriptionDTO> updatePrescription(@PathVariable UUID id,
                                                             @Valid @RequestBody PrescriptionDTO req) {
        return prescriptionService.findById(id).map(existing -> {
            existing.setMedication(req.getMedication());
            existing.setDosage(req.getDosage());
            existing.setInstructions(req.getInstructions());
            existing.setIssuedAt(java.util.Date.from(req.getIssuedAt()));
            existing.setExpiresAt(req.getExpiresAt() != null ? java.util.Date.from(req.getExpiresAt()) : null);
            Prescription updated = prescriptionService.save(existing);
            return ResponseEntity.ok(toDTO(updated));
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePrescription(@PathVariable UUID id) {
        prescriptionService.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    private PrescriptionDTO toDTO(Prescription p) {
        PrescriptionDTO dto = new PrescriptionDTO();
        dto.setId(p.getId());
        dto.setUserId(p.getUserId());
        dto.setMedication(p.getMedication());
        dto.setDosage(p.getDosage());
        dto.setInstructions(p.getInstructions());
        dto.setIssuedAt(p.getIssuedAt().toInstant());
        dto.setExpiresAt(p.getExpiresAt() != null ? p.getExpiresAt().toInstant() : null);
        return dto;
    }
}

