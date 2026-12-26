package org.example.booking.api;

import org.example.booking.model.Event;
import org.example.booking.model.Seat;
import org.example.booking.service.EventService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/events")
public class EventController {
    @Autowired
    private EventService eventService;

    @GetMapping
    public List<Event> getEvents() {
        return eventService.findAll();
    }

    @GetMapping("/{id}")
    public Event getEventById(@PathVariable Long id) {
        return eventService.findById(id);
    }

    @GetMapping("/{id}/seats")
    public List<Seat> getSeatsByEventId(@PathVariable Long id) {
        return eventService.findSeatsById(id);
    }
}
