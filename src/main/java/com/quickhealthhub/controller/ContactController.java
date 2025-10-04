package com.quickhealthhub.controller;

import com.quickhealthhub.dto.ContactMessageDTO;
import com.quickhealthhub.model.ContactMessage;
import com.quickhealthhub.service.ContactService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import java.util.UUID;
import java.time.Instant;

@RestController
@RequestMapping("/api/contact")
public class ContactController {
    @Autowired
    private ContactService contactService;

    @PostMapping
    public ResponseEntity<ContactMessageDTO> submitContact(@Valid @RequestBody ContactMessageDTO req) {
        ContactMessage message = new ContactMessage();
        message.setName(req.getName());
        message.setEmail(req.getEmail());
        message.setMessage(req.getMessage());
        message.setCreatedAt(java.util.Date.from(Instant.now()));
        ContactMessage saved = contactService.save(message);
        ContactMessageDTO dto = new ContactMessageDTO();
        dto.setId(saved.getId());
        dto.setName(saved.getName());
        dto.setEmail(saved.getEmail());
        dto.setMessage(saved.getMessage());
        dto.setCreatedAt(saved.getCreatedAt().toInstant());
        return ResponseEntity.status(201).body(dto);
    }
}

