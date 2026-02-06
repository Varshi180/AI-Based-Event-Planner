package com.eventplanner.eventplanner.controller;

import com.eventplanner.eventplanner.repository.EventRepository;
import com.eventplanner.eventplanner.repository.PaymentRepository;
import com.eventplanner.eventplanner.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/stats")
public class StatsController {

    @Autowired
    private EventRepository eventRepository;

    @Autowired
    private PaymentRepository paymentRepository;

    @Autowired
    private UserRepository userRepository;

    @GetMapping("/dashboard")
    public Map<String, Object> getDashboardStats() {
        Map<String, Object> stats = new HashMap<>();
        
        // Event statistics
        long totalEvents = eventRepository.count();
        long pendingEvents = eventRepository.findByStatus("PENDING").size();
        long paidEvents = eventRepository.findByStatus("PAID").size();
        long approvedEvents = eventRepository.findByStatus("APPROVED").size();
        
        // Payment statistics
        long totalPayments = paymentRepository.count();
        double totalRevenue = paymentRepository.findAll().stream()
            .mapToDouble(p -> p.getAmount() != null ? p.getAmount() : 0.0)
            .sum();
        
        // User statistics
        long totalUsers = userRepository.count();
        
        stats.put("totalEvents", totalEvents);
        stats.put("pendingEvents", pendingEvents);
        stats.put("paidEvents", paidEvents);
        stats.put("approvedEvents", approvedEvents);
        stats.put("totalPayments", totalPayments);
        stats.put("totalRevenue", totalRevenue);
        stats.put("totalUsers", totalUsers);
        stats.put("averageEventValue", totalPayments > 0 ? totalRevenue / totalPayments : 0);
        
        return stats;
    }

    @GetMapping("/revenue-by-type")
    public Map<String, Double> getRevenueByEventType() {
        Map<String, Double> revenueByType = new HashMap<>();
        
        paymentRepository.findAll().forEach(payment -> {
            eventRepository.findById(payment.getEventId()).ifPresent(event -> {
                String eventType = event.getEventType();
                revenueByType.merge(eventType, payment.getAmount(), Double::sum);
            });
        });
        
        return revenueByType;
    }
}
