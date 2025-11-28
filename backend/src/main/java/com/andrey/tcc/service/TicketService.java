package com.andrey.tcc.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.Base64;
import java.util.Optional;

import com.andrey.tcc.entity.Ticket;
import com.andrey.tcc.entity.User;
import com.andrey.tcc.entity.TicketUsage;
import com.andrey.tcc.repository.TicketRepository;
import com.andrey.tcc.repository.TicketUsageRepository;
import com.andrey.tcc.util.HmacUtil;

import org.springframework.beans.factory.annotation.Value;

@Service
public class TicketService {
    private final TicketRepository ticketRepository;
    private final TicketUsageRepository usageRepository;
    private final String qrSecret;

    public TicketService(TicketRepository ticketRepository, TicketUsageRepository usageRepository, @Value("${app.qr.secret}") String qrSecret) {
        this.ticketRepository = ticketRepository;
        this.usageRepository = usageRepository;
        this.qrSecret = qrSecret;
    }

    public Ticket createTicket(User user, int quantity, int priceCents, Instant expiresAt) {
        Ticket t = new Ticket();
        t.setUser(user);
        t.setQuantity(quantity);
        t.setPriceCents(priceCents);
        t.setStatus("PAID");
        t.setExpiresAt(expiresAt);
        ticketRepository.save(t);
        String payload = buildSignedPayload(t.getId(), t.getExpiresAt().toString());
        t.setQrPayload(payload);
        return ticketRepository.save(t);
    }

    private String buildSignedPayload(Long ticketId, String expiresAt) {
        String issued = Instant.now().toString();
        String plain = ticketId + "|" + issued + "|" + expiresAt;
        String sig = HmacUtil.hmacSha256(qrSecret, plain);
        String combined = plain + "|" + sig;
        return Base64.getUrlEncoder().withoutPadding().encodeToString(combined.getBytes());
    }

    @Transactional
    public synchronized boolean validatePayload(String base64payload, String validatedBy, String terminalInfo) {
        try {
            byte[] decoded = Base64.getUrlDecoder().decode(base64payload);
            String combined = new String(decoded);
            String[] parts = combined.split("\\|");
            if (parts.length < 4) return false;
            Long ticketId = Long.parseLong(parts[0]);
            String issued = parts[1];
            String expires = parts[2];
            String sig = parts[3];
            String recomputed = HmacUtil.hmacSha256(qrSecret, ticketId + "|" + issued + "|" + expires);
            if (!recomputed.equals(sig)) return false;
            Optional<Ticket> opt = ticketRepository.findById(ticketId);
            if (opt.isEmpty()) return false;
            Ticket t = opt.get();
            if (!"PAID".equals(t.getStatus())) return false;
            if (Instant.now().isAfter(Instant.parse(expires))) return false;
            t.setStatus("USED");
            ticketRepository.save(t);
            TicketUsage u = new TicketUsage();
            u.setTicket(t);
            u.setValidatedBy(validatedBy);
            u.setTerminalInfo(terminalInfo);
            usageRepository.save(u);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}
