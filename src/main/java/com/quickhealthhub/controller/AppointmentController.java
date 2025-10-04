package com.quickhealthhub.controller;

import com.quickhealthhub.dto.AppointmentDTO;
import com.quickhealthhub.dto.AppointmentCreateDTO;
import com.quickhealthhub.model.Appointment;
import com.quickhealthhub.service.AppointmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/appointments")
public class AppointmentController {
    @Autowired
    private AppointmentService appointmentService;

    @GetMapping
    public ResponseEntity<List<AppointmentDTO>> listAppointments(@AuthenticationPrincipal com.quickhealthhub.model.User user,
                                                                @RequestParam(required = false) UUID userId) {
        List<Appointment> appointments = (userId != null) ?
            appointmentService.findByUserId(userId) :
            appointmentService.findByUserId(user.getId());
        List<AppointmentDTO> dtos = appointments.stream().map(this::toDTO).collect(Collectors.toList());
        return ResponseEntity.ok(dtos);
    }

    @PostMapping
    public ResponseEntity<AppointmentDTO> createAppointment(@AuthenticationPrincipal com.quickhealthhub.model.User user,
                                                           @Valid @RequestBody AppointmentCreateDTO req) {
        Appointment appointment = new Appointment();
        appointment.setUserId(user.getId());
        appointment.setDoctor(req.getDoctor());
        appointment.setSpecialty(req.getSpecialty());
        appointment.setStartTime(java.util.Date.from(req.getStartTime()));
        appointment.setEndTime(req.getEndTime() != null ? java.util.Date.from(req.getEndTime()) : null);
        appointment.setReason(req.getReason());
        appointment.setStatus(Appointment.Status.SCHEDULED);
        Appointment saved = appointmentService.save(appointment);
        return ResponseEntity.status(201).body(toDTO(saved));
    }

    @GetMapping("/{id}")
    public ResponseEntity<AppointmentDTO> getAppointment(@PathVariable UUID id) {
        return appointmentService.findById(id)
            .map(this::toDTO)
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<AppointmentDTO> updateAppointment(@PathVariable UUID id,
                                                           @Valid @RequestBody AppointmentCreateDTO req) {
        return appointmentService.findById(id).map(existing -> {
            existing.setDoctor(req.getDoctor());
            existing.setSpecialty(req.getSpecialty());
            existing.setStartTime(java.util.Date.from(req.getStartTime()));
            existing.setEndTime(req.getEndTime() != null ? java.util.Date.from(req.getEndTime()) : null);
            existing.setReason(req.getReason());
            Appointment updated = appointmentService.save(existing);
            return ResponseEntity.ok(toDTO(updated));
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAppointment(@PathVariable UUID id) {
        appointmentService.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    private AppointmentDTO toDTO(Appointment a) {
        AppointmentDTO dto = new AppointmentDTO();
        dto.setId(a.getId());
        dto.setUserId(a.getUserId());
        dto.setDoctor(a.getDoctor());
        dto.setSpecialty(a.getSpecialty());
        dto.setStartTime(a.getStartTime().toInstant());
        dto.setEndTime(a.getEndTime() != null ? a.getEndTime().toInstant() : null);
        dto.setReason(a.getReason());
        dto.setStatus(a.getStatus().name());
        return dto;
    }
}

