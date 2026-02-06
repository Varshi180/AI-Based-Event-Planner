package com.eventplanner.eventplanner.controller;

import com.eventplanner.eventplanner.model.Review;
import com.eventplanner.eventplanner.repository.ReviewRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;
import java.util.stream.Collectors;

@Controller
public class TestimonialsController {
    
    @Autowired
    private ReviewRepository reviewRepository;
    
    @GetMapping("/testimonials")
    public String testimonials(Model model) {
        List<Review> allReviews = reviewRepository.findAll();
        
        // Get top reviews (4+ stars)
        List<Review> topReviews = allReviews.stream()
            .filter(r -> r.getRating() >= 4)
            .collect(Collectors.toList());
        
        // Calculate average rating
        double avgRating = allReviews.stream()
            .mapToInt(Review::getRating)
            .average()
            .orElse(0.0);
        
        model.addAttribute("reviews", topReviews);
        model.addAttribute("totalReviews", allReviews.size());
        model.addAttribute("averageRating", String.format("%.1f", avgRating));
        
        return "testimonials";
    }
}
