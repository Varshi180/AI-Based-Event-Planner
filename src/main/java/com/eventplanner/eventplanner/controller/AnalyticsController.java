package com.eventplanner.eventplanner.controller;

import com.eventplanner.eventplanner.model.Event;
import com.eventplanner.eventplanner.model.Payment;
import com.eventplanner.eventplanner.repository.EventRepository;
import com.eventplanner.eventplanner.repository.PaymentRepository;
import com.eventplanner.eventplanner.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;

@Controller
public class AnalyticsController {
    
    @Autowired
    private EventRepository eventRepository;
    
    @Autowired
    private PaymentRepository paymentRepository;
    
    @Autowired
    private UserRepository userRepository;
    
    @GetMapping("/admin/analytics")
    public String analyticsPage(Authentication authentication, Model model) {
        model.addAttribute("username", authentication.getName());
        
        List<Event> allEvents = eventRepository.findAll();
        List<Payment> allPayments = paymentRepository.findAll();
        
        // Basic stats
        model.addAttribute("totalEvents", allEvents.size());
        model.addAttribute("totalCustomers", allEvents.stream()
            .map(Event::getCustomerUsername)
            .distinct()
            .count());
        model.addAttribute("totalRevenue", allPayments.stream()
            .mapToDouble(p -> p.getAmount() != null ? p.getAmount() : 0.0).sum());
        
        return "admin-analytics";
    }
    
    @GetMapping("/admin/analytics/revenue-data")
    @ResponseBody
    public Map<String, Object> getRevenueData() {
        List<Payment> payments = paymentRepository.findAll();
        
        Map<String, Double> monthlyRevenue = new TreeMap<>();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM");
        
        for (Payment payment : payments) {
            if (payment.getCreatedAt() != null) {
                String month = payment.getCreatedAt().format(formatter);
                monthlyRevenue.merge(month, payment.getAmount() != null ? payment.getAmount() : 0.0, Double::sum);
            }
        }
        
        Map<String, Object> result = new HashMap<>();
        result.put("labels", new ArrayList<>(monthlyRevenue.keySet()));
        result.put("data", new ArrayList<>(monthlyRevenue.values()));
        
        return result;
    }
    
    @GetMapping("/admin/analytics/event-types")
    @ResponseBody
    public Map<String, Object> getEventTypesData() {
        List<Event> events = eventRepository.findAll();
        
        Map<String, Long> eventTypeCounts = events.stream()
            .collect(Collectors.groupingBy(Event::getEventType, Collectors.counting()));
        
        Map<String, Object> result = new HashMap<>();
        result.put("labels", new ArrayList<>(eventTypeCounts.keySet()));
        result.put("data", new ArrayList<>(eventTypeCounts.values()));
        
        return result;
    }
    
    @GetMapping("/admin/analytics/booking-trends")
    @ResponseBody
    public Map<String, Object> getBookingTrends() {
        List<Event> events = eventRepository.findAll();
        
        Map<String, Long> monthlyBookings = new TreeMap<>();
        DateTimeFormatter inputFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        DateTimeFormatter outputFormatter = DateTimeFormatter.ofPattern("yyyy-MM");
        
        for (Event event : events) {
            try {
                LocalDate date = LocalDate.parse(event.getEventDate(), inputFormatter);
                String month = date.format(outputFormatter);
                monthlyBookings.merge(month, 1L, Long::sum);
            } catch (Exception e) {
                // Skip invalid dates
            }
        }
        
        Map<String, Object> result = new HashMap<>();
        result.put("labels", new ArrayList<>(monthlyBookings.keySet()));
        result.put("data", new ArrayList<>(monthlyBookings.values()));
        
        return result;
    }
}
