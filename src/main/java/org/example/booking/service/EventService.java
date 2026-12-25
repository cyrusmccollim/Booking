package org.example.booking.service;

import org.example.booking.model.Event;
import org.example.booking.repository.EventRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EventService {
    @Autowired
    private EventRepository eventRepository;

    public EventService() {}

    public List<Event> findAll() {
        return eventRepository.getAllByStartTime();
    }

    public Event findById(Long id) {
        return eventRepository.findById(id).orElse(null);
    }
}
