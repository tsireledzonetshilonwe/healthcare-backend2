package com.quickhealthhub.service;

import com.quickhealthhub.model.ContactMessage;
import com.quickhealthhub.repository.ContactRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class ContactService {
    private final ContactRepository contactRepository;

    @Autowired
    public ContactService(ContactRepository contactRepository) {
        this.contactRepository = contactRepository;
    }

    public List<ContactMessage> findAll() {
        return contactRepository.findAll();
    }

    public Optional<ContactMessage> findById(UUID id) {
        return contactRepository.findById(id);
    }

    public ContactMessage save(ContactMessage message) {
        return contactRepository.save(message);
    }

    public void deleteById(UUID id) {
        contactRepository.deleteById(id);
    }
}

