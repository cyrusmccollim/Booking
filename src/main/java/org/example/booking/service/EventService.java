package org.example.booking.service;

import org.example.booking.exception.ResourceNotFoundException;
import org.example.booking.model.Event;
import org.example.booking.model.Seat;
import org.example.booking.repository.EventRepository;
import org.example.booking.repository.SeatRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;

@Service
public class EventService {
    @Autowired
    private EventRepository eventRepository;
    @Autowired
    private SeatRepository seatRepository;

    public EventService() {}

    public List<Event> findAll() {
        return eventRepository.getAllByStartTime(Instant.now());
    }

    public Event findById(Long id) {
        return eventRepository.findById(id, Instant.now())
                              .orElseThrow(() -> new ResourceNotFoundException(Event.class, id));
    }

    public List<Seat> findSeatsById(Long id) {
        return seatRepository.findSeatsByEventId(id, Instant.now());
    }
}
