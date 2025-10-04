package com.quickhealthhub.service;

import com.quickhealthhub.model.User;
import com.quickhealthhub.model.Appointment;
import com.quickhealthhub.model.Prescription;
import com.quickhealthhub.model.ContactMessage;
import com.quickhealthhub.repository.UserRepository;
import com.quickhealthhub.repository.AppointmentRepository;
import com.quickhealthhub.repository.PrescriptionRepository;
import com.quickhealthhub.repository.ContactRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class AppointmentService {
    private final AppointmentRepository appointmentRepository;

    @Autowired
    public AppointmentService(AppointmentRepository appointmentRepository) {
        this.appointmentRepository = appointmentRepository;
    }

    public List<Appointment> findAll() {
        return appointmentRepository.findAll();
    }

    public List<Appointment> findByUserId(UUID userId) {
        return appointmentRepository.findByUserId(userId);
    }

    public Optional<Appointment> findById(UUID id) {
        return appointmentRepository.findById(id);
    }

    public Appointment save(Appointment appointment) {
        return appointmentRepository.save(appointment);
    }

    public void deleteById(UUID id) {
        appointmentRepository.deleteById(id);
    }
}

