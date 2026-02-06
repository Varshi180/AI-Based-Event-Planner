package com.eventplanner.eventplanner.service;

import com.eventplanner.eventplanner.model.Review;
import com.eventplanner.eventplanner.repository.ReviewRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class ReviewService {

    @Autowired
    private ReviewRepository reviewRepository;

    public List<Review> getAllReviews() {
        return reviewRepository.findAll();
    }

    public List<Review> getReviewsByEventId(Long eventId) {
        return reviewRepository.findByEventId(eventId);
    }

    public Optional<Review> getReviewByEventAndUser(Long eventId, Long userId) {
        return reviewRepository.findByEventIdAndUserId(eventId, userId);
    }

    public Review saveReview(Review review) {
        review.setCreatedAt(LocalDateTime.now());
        return reviewRepository.save(review);
    }

    public Double getAverageRating(Long eventId) {
        Double avg = reviewRepository.getAverageRatingForEvent(eventId);
        return avg != null ? avg : 0.0;
    }

    public boolean hasUserReviewed(Long eventId, Long userId) {
        return reviewRepository.findByEventIdAndUserId(eventId, userId).isPresent();
    }
}
