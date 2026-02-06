package com.eventplanner.eventplanner.controller;

import com.eventplanner.eventplanner.model.Enquiry;
import com.eventplanner.eventplanner.repository.EnquiryRepository;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class EnquiryController {

    @Autowired
    private EnquiryRepository enquiryRepository;

    // Show enquiry form
    @GetMapping("/enquiry")
    public String showEnquiryForm(Model model) {
        model.addAttribute("enquiry", new Enquiry());
        return "enquiry";
    }

    // Submit enquiry (create NEW enquiry row in database)
    @PostMapping("/enquiry")
    public String submitEnquiry(@ModelAttribute Enquiry enquiry, Model model) {
        try {
            // Make sure the email has no extra spaces
            enquiry.setEmail(enquiry.getEmail().trim());
            enquiry.setStatus("NEW");
            enquiryRepository.save(enquiry);
            
            String savedEmail = enquiry.getEmail();
            model.addAttribute("message", "Your enquiry has been submitted! We will contact you soon.");
            model.addAttribute("enquiry", new Enquiry());
            model.addAttribute("customerEmail", savedEmail);
        } catch (Exception e) {
            model.addAttribute("error", "Failed to submit enquiry. Please try again.");
            model.addAttribute("enquiry", enquiry);
        }
        return "enquiry";
    }

    // Customer views all their enquiries and replies by email (status page)
    @GetMapping("/enquiry/status")
    public String enquiryStatus(@RequestParam String email, Model model) {
        if (email == null || email.trim().isEmpty()) {
            model.addAttribute("enquiries", List.of());
            model.addAttribute("customerEmail", "");
            return "enquiry-status";
        }
        email = email.trim(); // Remove whitespace
        List<Enquiry> enquiries = enquiryRepository.findByEmail(email);
        model.addAttribute("enquiries", enquiries);
        model.addAttribute("customerEmail", email);
        return "enquiry-status";
    }
}
