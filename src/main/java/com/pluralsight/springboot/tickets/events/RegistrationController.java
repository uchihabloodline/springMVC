package com.pluralsight.springboot.tickets.events;

import com.pluralsight.springboot.tickets.registration.Registration;
import com.pluralsight.springboot.tickets.registration.RegistrationRepository;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.NoSuchElementException;

@RestController
@RequestMapping(path = "/registrations")
public class RegistrationController {
    private final RegistrationRepository registrationRepository;
    public RegistrationController(RegistrationRepository registrationRepository) {
        this.registrationRepository = registrationRepository;
    }
    @Valid
    @PostMapping
    public Registration create(@RequestBody @Valid Registration registration) {
        return registrationRepository.create(registration);
    }
    @GetMapping(path = "/{ticketCode}")
    public Registration get(String ticketCode) {
        return registrationRepository.findByTicketCode(ticketCode)
                .orElseThrow(() -> new NoSuchElementException("Registration with ticket code " + ticketCode + " not found"));
    }
    @PutMapping
    public Registration update(@RequestBody Registration registration) {
        return registrationRepository.update(registration);
    }
    @DeleteMapping(path = "/{ticketCode}")
    public Registration delete(String ticketCode) {
        return registrationRepository.deleteByTicketCode(ticketCode);
    }



}
