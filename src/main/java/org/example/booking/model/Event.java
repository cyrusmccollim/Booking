package org.example.booking.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.time.Instant;

@Entity
@Table(name = "event")
public class Event {
    @Id
    private Long id;

    @Column(name = "name")
    private String name;

    @Column(name = "start_time")
    private Instant startTime;

    @Column(name = "ticket_price")
    private Long ticketPrice;

    @Column(name = "venue_id")
    private Integer venueId;

    protected Event() {
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public Instant getStartTime() {
        return startTime;
    }

    public Long getTicketPrice() {
        return ticketPrice;
    }

    public Integer getVenueId() {
        return venueId;
    }
}