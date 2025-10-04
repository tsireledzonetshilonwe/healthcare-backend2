package com.quickhealthhub.repository;

import com.quickhealthhub.model.ContactMessage;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.UUID;

public interface ContactRepository extends JpaRepository<ContactMessage, UUID> {
}

