package com.eventplanner.eventplanner.controller;

import com.eventplanner.eventplanner.model.VenueAvailability;
import com.eventplanner.eventplanner.service.VenueAvailabilityService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Controller
public class VenueAvailabilityController {
    
    @Autowired
    private VenueAvailabilityService venueAvailabilityService;
    
    @GetMapping("/admin/venue-availability")
    public String venueAvailabilityPage(Authentication authentication, Model model) {
        model.addAttribute("username", authentication.getName());
        model.addAttribute("availabilities", venueAvailabilityService.getAllAvailability());
        return "admin-venue-availability";
    }
    
    @PostMapping("/admin/venue-availability/block")
    public String blockDate(@RequestParam String venueName,
                           @RequestParam String date,
                           @RequestParam String reason) {
        venueAvailabilityService.markDateUnavailable(venueName, LocalDate.parse(date), reason);
        return "redirect:/admin/venue-availability?blocked";
    }
    
    @PostMapping("/admin/venue-availability/unblock/{id}")
    public String unblockDate(@PathVariable Long id) {
        venueAvailabilityService.unblockDate(id);
        return "redirect:/admin/venue-availability?unblocked";
    }
    
    @GetMapping("/api/venue-availability/check")
    @ResponseBody
    public Map<String, Boolean> checkAvailability(@RequestParam String venue, 
                                                   @RequestParam String date) {
        boolean available = venueAvailabilityService.isVenueAvailable(venue, LocalDate.parse(date));
        Map<String, Boolean> response = new HashMap<>();
        response.put("available", available);
        return response;
    }
}
