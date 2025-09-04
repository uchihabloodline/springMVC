package com.pluralsight.springboot.tickets.events;

import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.NoSuchElementException;

@RestController
public class EventController {
    private final EventRepository eventRepository;
    private final OrganizerRepository organizerRepository;
    private final ProductRepository productRepository;

    public EventController(EventRepository eventRepository, OrganizerRepository organizerRepository,
                           ProductRepository productRepository) {
        this.eventRepository = eventRepository;
        this.organizerRepository = organizerRepository;
        this.productRepository = productRepository;
    }
    @RequestMapping(method = RequestMethod.GET, path = "/organizers")
    public List<Organizer> getOrganizers() {
        return organizerRepository.findAll();
    }
    @GetMapping(path = "/events", params = "organizerId")
    public List<Event> getEventByOrganizer(@RequestParam("organizerId") int organizerId) {
        return eventRepository.findByOrganizerId(organizerId);
    }
    @RequestMapping(method = RequestMethod.GET, path = "/events/{id}")
    public Event getEventById(@PathVariable("id") int eventId) {
        return eventRepository.findById(eventId).orElseThrow(() -> new NoSuchElementException(
                "Event with id " + eventId + " not found"));
    }
    @GetMapping(path = "/products/{eventId}")
    public Product getProductByEventId(@PathVariable("eventId") int eventId) {
        return productRepository.findByEventId(eventId).orElseThrow(
                () -> new NoSuchElementException("Product for event with id " + eventId + " not found")
        );
    }

}
