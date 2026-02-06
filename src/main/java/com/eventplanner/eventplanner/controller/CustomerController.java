package com.eventplanner.eventplanner.controller;

import com.eventplanner.eventplanner.model.Enquiry;
import com.eventplanner.eventplanner.model.Event;
import com.eventplanner.eventplanner.model.User;
import com.eventplanner.eventplanner.repository.EnquiryRepository;
import com.eventplanner.eventplanner.repository.UserRepository;
import com.eventplanner.eventplanner.service.EventService;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/customer")
public class CustomerController {

    @Autowired
    private EventService eventService;

    @Autowired
    private EnquiryRepository enquiryRepository;

    @Autowired
    private UserRepository userRepository;

    @GetMapping("/dashboard")
    public String dashboard(Authentication authentication, Model model,
                            @RequestParam(required = false) String success,
                            @RequestParam(required = false) String error) {
        String username = authentication.getName();
        Optional<User> userOpt = userRepository.findByUsername(username);
        String userEmail = userOpt.map(User::getEmail).orElse("").trim();
        List<Enquiry> userEnquiries = userEmail.isEmpty()
                ? List.of()
                : enquiryRepository.findByEmail(userEmail);

        model.addAttribute("username", username);
        model.addAttribute("events", eventService.getEventsByCustomer(username));
        
        // Handle success messages
        if ("booking_submitted".equals(success)) {
            model.addAttribute("message", "Event booking submitted! Waiting for admin approval.");
        } else if ("review_submitted".equals(success)) {
            model.addAttribute("message", "Thank you for your review!");
        }
        
        // Handle error messages
        if ("not_approved".equals(error)) {
            model.addAttribute("errorMessage", "This event is not yet approved by admin!");
        } else if ("event_not_completed".equals(error)) {
            model.addAttribute("errorMessage", "You can only review events after the event date has passed!");
        } else if ("already_reviewed".equals(error)) {
            model.addAttribute("errorMessage", "You have already reviewed this event!");
        }
        
        model.addAttribute("enquiries", userEnquiries);
        return "customer-dashboard";
    }

    @GetMapping("/book-event")
    public String showBookingForm(Model model) {
        model.addAttribute("event", new Event());
        return "book-event";
    }

    @PostMapping("/book-event")
    public String bookEvent(@ModelAttribute Event event, Authentication authentication, Model model) {
        event.setCustomerUsername(authentication.getName());
        // EventService will set status to PENDING
        Event savedEvent = eventService.createEvent(event);

        // Redirect to dashboard with success message
        return "redirect:/customer/dashboard?success=booking_submitted";
    }
    
    @GetMapping("/my-reviews")
    public String myReviews(Authentication authentication, Model model) {
        String username = authentication.getName();
        List<Event> allEvents = eventService.getEventsByCustomer(username);
        
        // Filter only completed events (date has passed and status is PAID or REVIEWED)
        List<Event> completedEvents = allEvents.stream()
            .filter(event -> {
                try {
                    java.time.LocalDate eventDate = java.time.LocalDate.parse(event.getEventDate());
                    java.time.LocalDate today = java.time.LocalDate.now();
                    return eventDate.isBefore(today) && 
                           ("PAID".equals(event.getStatus()) || "REVIEWED".equals(event.getStatus()));
                } catch (Exception e) {
                    return false;
                }
            })
            .collect(java.util.stream.Collectors.toList());
        
        model.addAttribute("completedEvents", completedEvents);
        return "my-reviews";
    }
}
