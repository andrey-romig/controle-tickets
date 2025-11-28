package com.andrey.tcc.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;

@Entity
@Table(name = "ticket_usages")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class TicketUsage {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne(fetch = FetchType.LAZY)
    private Ticket ticket;
    private String validatedBy;
    private Instant validatedAt = Instant.now();
    @Column(columnDefinition = "text")
    private String terminalInfo;
}
