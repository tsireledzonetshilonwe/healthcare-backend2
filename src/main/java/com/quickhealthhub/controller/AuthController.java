package com.quickhealthhub.controller;

import com.quickhealthhub.dto.AuthRequest;
import com.quickhealthhub.dto.AuthResponse;
import com.quickhealthhub.dto.SignupRequest;
import com.quickhealthhub.dto.UserDTO;
import com.quickhealthhub.model.User;
import com.quickhealthhub.service.AuthService;
import com.quickhealthhub.service.UserService;
import com.quickhealthhub.config.JwtService;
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
    @Autowired
    private JwtService jwtService;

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
                String token = jwtService.generateToken(user.getId(), java.util.List.of("USER"));
                AuthResponse resp = new AuthResponse();
                resp.setAccessToken(token);
                resp.setExpiresIn(3600);
                return ResponseEntity.ok(resp);
            })
            .orElse(ResponseEntity.status(401).build());
    }
}
