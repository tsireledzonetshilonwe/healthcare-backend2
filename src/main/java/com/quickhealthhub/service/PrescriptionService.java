package com.quickhealthhub.service;

import com.quickhealthhub.model.Prescription;
import com.quickhealthhub.repository.PrescriptionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class PrescriptionService {
    private final PrescriptionRepository prescriptionRepository;

    @Autowired
    public PrescriptionService(PrescriptionRepository prescriptionRepository) {
        this.prescriptionRepository = prescriptionRepository;
    }

    public List<Prescription> findAll() {
        return prescriptionRepository.findAll();
    }

    public List<Prescription> findByUserId(UUID userId) {
        return prescriptionRepository.findByUserId(userId);
    }

    public Optional<Prescription> findById(UUID id) {
        return prescriptionRepository.findById(id);
    }

    public Prescription save(Prescription prescription) {
        return prescriptionRepository.save(prescription);
    }

    public void deleteById(UUID id) {
        prescriptionRepository.deleteById(id);
    }
}

