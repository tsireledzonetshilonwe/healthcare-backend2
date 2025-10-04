package com.quickhealthhub.controller;

import com.quickhealthhub.dto.AuthRequest;
import com.quickhealthhub.dto.AuthResponse;
import com.quickhealthhub.dto.SignupRequest;
import com.quickhealthhub.dto.UserDTO;
import com.quickhealthhub.model.User;
import com.quickhealthhub.service.AuthService;
import com.quickhealthhub.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    @Autowired
    private AuthService authService;
    @Autowired
    private UserService userService;

    @PostMapping("/signup")
    public ResponseEntity<UserDTO> signup(@Valid @RequestBody SignupRequest request) {
        User user = new User();
        user.setEmail(request.getEmail());
        user.setPassword(authService.encodePassword(request.getPassword()));
        user.setFullName(request.getFullName());
        user.setPhone(request.getPhone());
        user.setRoles("USER");
        User saved = userService.save(user);
        UserDTO dto = new UserDTO();
        dto.setId(saved.getId());
        dto.setEmail(saved.getEmail());
        dto.setFullName(saved.getFullName());
        dto.setPhone(saved.getPhone());
        dto.setRoles(java.util.List.of("USER"));
        return ResponseEntity.status(201).body(dto);
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@Valid @RequestBody AuthRequest request) {
        return authService.authenticate(request.getEmail(), request.getPassword())
            .map(user -> {
                AuthResponse resp = new AuthResponse();
                resp.setAccessToken("dummy-token"); // No JWT, so return a dummy token or null
                resp.setExpiresIn(3600);
                return ResponseEntity.ok(resp);
            })
            .orElse(ResponseEntity.status(401).build());
    }
}
