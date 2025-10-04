package com.quickhealthhub.controller;

import com.quickhealthhub.dto.UserDTO;
import com.quickhealthhub.dto.ProfileUpdate;
import com.quickhealthhub.model.User;
import com.quickhealthhub.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import java.util.UUID;

@RestController
@RequestMapping("/api/users")
public class UserController {
    @Autowired
    private UserService userService;

    @GetMapping("/me")
    public ResponseEntity<UserDTO> getCurrentUser(@AuthenticationPrincipal User user) {
        if (user == null) return ResponseEntity.status(401).build();
        UserDTO dto = new UserDTO();
        dto.setId(user.getId());
        dto.setEmail(user.getEmail());
        dto.setFullName(user.getFullName());
        dto.setPhone(user.getPhone());
        dto.setRoles(user.getRoleList().stream().map(Enum::name).toList());
        return ResponseEntity.ok(dto);
    }

    @PutMapping("/me")
    public ResponseEntity<UserDTO> updateProfile(@AuthenticationPrincipal User user, @Valid @RequestBody ProfileUpdate update) {
        if (user == null) return ResponseEntity.status(401).build();
        user.setFullName(update.getFullName());
        user.setPhone(update.getPhone());
        User saved = userService.save(user);
        UserDTO dto = new UserDTO();
        dto.setId(saved.getId());
        dto.setEmail(saved.getEmail());
        dto.setFullName(saved.getFullName());
        dto.setPhone(saved.getPhone());
        dto.setRoles(saved.getRoleList().stream().map(Enum::name).toList());
        return ResponseEntity.ok(dto);
    }
}
