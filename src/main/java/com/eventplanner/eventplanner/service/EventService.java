package com.eventplanner.eventplanner.service;

import com.eventplanner.eventplanner.model.Event;
import com.eventplanner.eventplanner.repository.EventRepository;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class EventService {

    @Autowired
    private EventRepository eventRepository;

    // Used when customer creates a new event
    public Event createEvent(Event event) {
        event.setStatus("PENDING");
        return eventRepository.save(event);
    }

    // Used on customer dashboard
    public List<Event> getEventsByCustomer(String username) {
        return eventRepository.findByCustomerUsername(username);
    }

    // Return ALL events (use with care in admin)
    public List<Event> getAllEvents() {
        return eventRepository.findAll();
    }

    // Only pending events, for admin dashboard
    public List<Event> getPendingEvents() {
        return eventRepository.findByStatus("PENDING");
    }

    // Only APPROVED events (for /admin/events)
    public List<Event> getApprovedEvents() {
        return eventRepository.findByStatus("APPROVED");
    }

    public void approveEvent(Long id) {
        Event event = eventRepository.findById(id).orElse(null);
        if (event != null) {
            event.setStatus("APPROVED");
            eventRepository.save(event);
        }
    }

    public void rejectEvent(Long id) {
        Event event = eventRepository.findById(id).orElse(null);
        if (event != null) {
            event.setStatus("REJECTED");
            eventRepository.save(event);
        }
    }
}
