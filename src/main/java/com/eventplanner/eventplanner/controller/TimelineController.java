package com.eventplanner.eventplanner.controller;

import com.eventplanner.eventplanner.model.Event;
import com.eventplanner.eventplanner.repository.EventRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Controller
public class TimelineController {
    
    @Autowired
    private EventRepository eventRepository;
    
    @GetMapping("/event-timeline")
    public String eventTimeline(Authentication authentication, Model model) {
        String username = authentication.getName();
        List<Event> events = eventRepository.findByCustomerUsername(username);
        
        // Calculate which events are completed based on date
        Map<Long, Boolean> eventCompletedMap = new HashMap<>();
        LocalDate today = LocalDate.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        
        for (Event event : events) {
            try {
                LocalDate eventDate = LocalDate.parse(event.getEventDate(), formatter);
                boolean isCompleted = eventDate.isBefore(today) || eventDate.isEqual(today);
                eventCompletedMap.put(event.getId(), isCompleted);
            } catch (Exception e) {
                eventCompletedMap.put(event.getId(), false);
            }
        }
        
        model.addAttribute("username", username);
        model.addAttribute("events", events);
        model.addAttribute("eventCompletedMap", eventCompletedMap);
        model.addAttribute("today", today.format(formatter));
        
        return "event-timeline";
    }
}
