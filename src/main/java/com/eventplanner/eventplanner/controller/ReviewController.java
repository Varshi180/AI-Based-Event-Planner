package com.eventplanner.eventplanner.controller;

import com.eventplanner.eventplanner.model.Event;
import com.eventplanner.eventplanner.model.Review;
import com.eventplanner.eventplanner.model.User;
import com.eventplanner.eventplanner.repository.EventRepository;
import com.eventplanner.eventplanner.repository.UserRepository;
import com.eventplanner.eventplanner.service.ReviewService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Optional;

@Controller
public class ReviewController {

    @Autowired
    private ReviewService reviewService;

    @Autowired
    private EventRepository eventRepository;

    @Autowired
    private UserRepository userRepository;

    @GetMapping("/review/add")
    public String showReviewForm(@RequestParam Long eventId, 
                                 Authentication authentication, 
                                 Model model) {
        String username = authentication.getName();
        Optional<Event> eventOpt = eventRepository.findById(eventId);
        Optional<User> userOpt = userRepository.findByUsername(username);

        if (eventOpt.isEmpty() || userOpt.isEmpty()) {
            return "redirect:/customer/dashboard?error=invalid";
        }

        Event event = eventOpt.get();
        User user = userOpt.get();

        // Check if event is completed
        if (!isEventCompleted(event)) {
            return "redirect:/customer/dashboard?error=event_not_completed";
        }

        // Check if user already reviewed
        if (reviewService.hasUserReviewed(eventId, user.getId())) {
            return "redirect:/customer/dashboard?error=already_reviewed";
        }

        model.addAttribute("event", event);
        model.addAttribute("user", user);
        return "review-form";
    }

    @PostMapping("/review/submit")
    public String submitReview(@RequestParam Long eventId,
                              @RequestParam Integer rating,
                              @RequestParam String comment,
                              Authentication authentication) {
        String username = authentication.getName();
        Optional<Event> eventOpt = eventRepository.findById(eventId);
        Optional<User> userOpt = userRepository.findByUsername(username);

        if (eventOpt.isEmpty() || userOpt.isEmpty()) {
            return "redirect:/customer/dashboard?error=invalid";
        }

        Event event = eventOpt.get();
        User user = userOpt.get();

        Review review = new Review();
        review.setEventId(eventId);
        review.setUserId(user.getId());
        review.setUsername(username);
        review.setEventName(event.getEventName());
        review.setRating(rating);
        review.setComment(comment);

        reviewService.saveReview(review);

        // Update event status to REVIEWED
        event.setStatus("REVIEWED");
        eventRepository.save(event);

        return "redirect:/customer/dashboard?success=review_submitted";
    }

    @GetMapping("/admin/reviews")
    public String viewAllReviews(Model model) {
        model.addAttribute("reviews", reviewService.getAllReviews());
        return "admin-reviews";
    }

    private boolean isEventCompleted(Event event) {
        try {
            LocalDate eventDate = LocalDate.parse(event.getEventDate(), 
                DateTimeFormatter.ofPattern("yyyy-MM-dd"));
            LocalDate today = LocalDate.now();
            // Event is completed only if date has passed AND status is PAID
            return eventDate.isBefore(today) && "PAID".equals(event.getStatus());
        } catch (Exception e) {
            return false;
        }
    }
}
