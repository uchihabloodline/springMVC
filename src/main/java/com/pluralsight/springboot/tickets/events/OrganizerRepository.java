package com.pluralsight.springboot.tickets.events;

import org.springframework.stereotype.Repository;

import java.util.Arrays;
import java.util.List;

@Repository
public class OrganizerRepository {
    private final List<Organizer> organizerList = Arrays.asList(
            new Organizer(101, "Pluralsight", "Online training"),
            new Organizer(102, "Microsoft", "Software development"),
            new Organizer(103, "Oracle", "Software development")
    );

    public List<Organizer> findAll() {
        return organizerList;
    }
}
