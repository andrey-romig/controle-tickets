package com.andrey.tcc.service;

import org.springframework.stereotype.Service;
import com.andrey.tcc.repository.UserRepository;
import com.andrey.tcc.entity.User;
import com.andrey.tcc.util.PasswordUtil;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Value;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import java.util.Date;

@Service
public class AuthService {
    private final UserRepository userRepository;
    private final String jwtSecret;
    private final long jwtExpirationMs;

    public AuthService(UserRepository userRepository,
                       @Value("${app.jwt.secret}") String jwtSecret,
                       @Value("${app.jwt.expiration-ms}") long jwtExpirationMs) {
        this.userRepository = userRepository;
        this.jwtSecret = jwtSecret;
        this.jwtExpirationMs = jwtExpirationMs;
    }

    public User register(String name, String email, String password) {
        User u = new User();
        u.setName(name);
        u.setEmail(email);
        u.setPasswordHash(PasswordUtil.hash(password));
        u.setRole("STUDENT");
        return userRepository.save(u);
    }

    public Optional<String> login(String email, String rawPassword) {
        return userRepository.findByEmail(email)
                .filter(u -> PasswordUtil.matches(rawPassword, u.getPasswordHash()))
                .map(u -> generateToken(u));
    }

    private String generateToken(User u) {
        Date now = new Date();
        Date exp = new Date(now.getTime() + jwtExpirationMs);
        return Jwts.builder()
                .setSubject(u.getId().toString())
                .claim("role", u.getRole())
                .setIssuedAt(now)
                .setExpiration(exp)
                .signWith(io.jsonwebtoken.security.Keys.hmacShaKeyFor(jwtSecret.getBytes()))
                .compact();
    }
}
