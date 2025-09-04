package com.pluralsight.springboot.tickets.registration;

import org.springframework.stereotype.Repository;

import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

@Repository
public class RegistrationRepository {
    private static final AtomicInteger ID_GENERATOR = new AtomicInteger();
    private final Map<String, Registration> registrationsByTicketCode = new ConcurrentHashMap<>();

    public Registration create(Registration registration) {
        int id = ID_GENERATOR.incrementAndGet();
        String ticketCode = UUID.randomUUID().toString();

        var saved = new Registration(id, registration.productId(), ticketCode, registration.attendeeName());
        registrationsByTicketCode.put(ticketCode, saved);
        return saved;
    }

    public Optional<Registration> findByTicketCode(String ticketCode) {
        return Optional.ofNullable(registrationsByTicketCode.get(ticketCode));
    }
    public Registration update(Registration registration) {
        String ticketCode = registration.ticketCode();
        Optional<Registration> existing = findByTicketCode(ticketCode);
        if(existing.isPresent()) {
            return registrationsByTicketCode.computeIfPresent(ticketCode, (key, value) -> registration);
        } else {
            throw new NoSuchElementException("\"Registration with ticket code \" + ticketCode + \" not found\"");
        }
    }
    public Registration deleteByTicketCode(String ticketCode) {
        Optional<Registration> exist = findByTicketCode(ticketCode);
        if(exist.isPresent()) {
            return registrationsByTicketCode.remove(ticketCode);
        }
        throw new NoSuchElementException("\"Registration with ticket code \" + ticketCode + \" not found\"");
    }
}
