package com.andrey.tcc.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.beans.factory.annotation.Autowired;
import com.andrey.tcc.service.AuthService;
import com.andrey.tcc.dto.AuthRequest;
import com.andrey.tcc.dto.AuthResponse;
import com.andrey.tcc.entity.User;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody AuthRequest req) {
        User u = authService.register(req.getName(), req.getEmail(), req.getPassword());
        return ResponseEntity.status(201).body(u);
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody AuthRequest req) {
        return authService.login(req.getEmail(), req.getPassword())
                .map(token -> ResponseEntity.ok(new AuthResponse(token)))
                .orElse(ResponseEntity.status(401).build());
    }
}
