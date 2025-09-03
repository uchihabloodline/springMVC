package com.pluralsight.springboot.tickets.events;

import java.lang.Record;
import java.time.LocalDate;
import java.time.LocalDateTime;

public record Event (
        int id,
        String name,
        Organizer organizer,
        Venue venue,
        LocalDate startDate,
        LocalDate endDate
) {
}
