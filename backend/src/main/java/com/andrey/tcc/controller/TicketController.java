package com.andrey.tcc.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.stream.Collectors;

import com.andrey.tcc.service.TicketService;
import com.andrey.tcc.service.AuthService;
import com.andrey.tcc.repository.UserRepository;
import com.andrey.tcc.dto.TicketRequest;
import com.andrey.tcc.entity.Ticket;
import com.andrey.tcc.entity.User;

@RestController
@RequestMapping("/api/tickets")
public class TicketController {

    @Autowired
    private TicketService ticketService;
    @Autowired
    private UserRepository userRepository;

    @PostMapping
    public ResponseEntity<?> create(@RequestHeader("X-User-Id") Long userId, @RequestBody TicketRequest req) {
        User user = userRepository.findById(userId).orElse(null);
        if (user == null) return ResponseEntity.status(404).body("User not found");
        Instant expires = Instant.now().plus(12, ChronoUnit.HOURS);
        Ticket t = ticketService.createTicket(user, req.getQuantity() == null ? 1 : req.getQuantity(),
                req.getPriceCents() == null ? 1000 : req.getPriceCents(), expires);
        return ResponseEntity.status(201).body(t);
    }

    @PostMapping("/validate")
    public ResponseEntity<?> validate(@RequestParam("payload") String payload,
                                      @RequestParam(value = "by", required = false) String by,
                                      @RequestParam(value = "terminal", required = false) String terminal) {
        boolean ok = ticketService.validatePayload(payload, by == null ? "terminal" : by, terminal);
        if (ok) return ResponseEntity.ok("VALID");
        return ResponseEntity.status(400).body("INVALID");
    }
}
