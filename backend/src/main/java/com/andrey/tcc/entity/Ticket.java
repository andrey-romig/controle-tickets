package com.andrey.tcc.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;

@Entity
@Table(name = "tickets")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Ticket {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne(fetch = FetchType.LAZY)
    private User user;
    private Integer quantity = 1;
    private Integer priceCents;
    private String status;
    @Column(columnDefinition = "text")
    private String qrPayload;
    private Instant createdAt = Instant.now();
    private Instant expiresAt;
}
