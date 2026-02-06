package com.eventplanner.eventplanner.controller;

import com.eventplanner.eventplanner.model.Enquiry;
import com.eventplanner.eventplanner.service.EventService;
import com.eventplanner.eventplanner.repository.EnquiryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    private EventService eventService;

    @Autowired
    private EnquiryRepository enquiryRepository;

    @Autowired
    private com.eventplanner.eventplanner.repository.PaymentRepository paymentRepository;

    @GetMapping("/dashboard")
    public String dashboard(Authentication authentication, Model model) {
        model.addAttribute("username", authentication.getName());
        model.addAttribute("pendingEvents", eventService.getPendingEvents());
        model.addAttribute("allEvents", eventService.getAllEvents());
        model.addAttribute("enquiries", enquiryRepository.findAll());
        
        // Statistics
        model.addAttribute("totalEvents", eventService.getAllEvents().size());
        model.addAttribute("totalPayments", paymentRepository.findAll().size());
        model.addAttribute("totalRevenue", paymentRepository.findAll().stream()
            .mapToDouble(p -> p.getAmount() != null ? p.getAmount() : 0.0).sum());
        
        return "admin-dashboard";
    }

    // BOOKINGS: now shows all APPROVED events only!
    @GetMapping("/bookings")
    public String bookings(Model model) {
        model.addAttribute("approvedEvents", eventService.getApprovedEvents());
        return "admin-bookings";
    }

    @GetMapping("/enquiries")
    public String enquiries(Model model) {
        model.addAttribute("enquiries", enquiryRepository.findAll());
        return "admin-enquiries";
    }

    @PostMapping("/approve/{id}")
    public String approveEvent(@PathVariable Long id) {
        eventService.approveEvent(id);
        return "redirect:/admin/dashboard?approved";
    }

    @PostMapping("/reject/{id}")
    public String rejectEvent(@PathVariable Long id) {
        eventService.rejectEvent(id);
        return "redirect:/admin/dashboard?rejected";
    }

    @PostMapping("/enquiries/reply/{id}")
    public String replyToEnquiry(@PathVariable Long id, @RequestParam String response) {
        enquiryRepository.findById(id).ifPresent(enquiry -> {
            enquiry.setResponse(response);
            enquiry.setStatus("RESPONDED");
            enquiryRepository.save(enquiry);
        });
        return "redirect:/admin/enquiries?reply";
    }
}
