package com.pluralsight.springboot.tickets.events;

import org.springframework.stereotype.Repository;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

@Repository
public class VenueRepository {
    private final List<Venue> venues = Arrays.asList(
            new Venue(1, "Microsoft", "Redmond", "WA", "USA"),
            new Venue(2, "Oracle", "Redwood", "CA", "USA")
    );
    public Optional<Venue> findById(int id) {
        return venues.stream().filter(venue -> venue.id() == id).findAny();
    }
    public List<Venue> findAll() {
        return venues;
    }
}
