package com.pluralsight.springboot.tickets.events;

import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Repository
public class ProductRepository {
    private final List<Product> products = List.of(
            new Product(1, 1, "Pluralsight", "Online training", new BigDecimal(0)),
            new Product(2, 1, "Microsoft", "Software development", new BigDecimal(0)),
            new Product(3, 2, "Oracle", "Software development", new BigDecimal(0)),
            new Product(803, 502, "Standard", "Developer Day Ticket", new BigDecimal("195.50")),
            new Product(804, 503, "Regular", "Regular Entrance", new BigDecimal("35.00")),
            new Product(805, 503, "VIP", "VIP Bonus Entrance", new BigDecimal("65.00"))
    );

    public Optional<Product> findByEventId(int eventId) {
        return products.stream().filter(product -> product.eventId() == eventId).findAny();
    }
    public List<Product> findAll() {
        return products;
    }
}