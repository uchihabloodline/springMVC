package com.pluralsight.springboot.tickets.registration;

import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

@Repository
public class RegistrationRepository {
    private static final AtomicInteger ID_GENERATOR = new AtomicInteger();
    private final Map<String, Registration> registrationsByTicketCode = new ConcurrentHashMap<>();

}
