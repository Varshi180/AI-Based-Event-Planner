package com.eventplanner.eventplanner.service;

import com.eventplanner.eventplanner.model.Event;
import com.eventplanner.eventplanner.repository.EventRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.Month;
import java.util.*;

@Service
public class AISuggestionsService {

    @Autowired
    private EventRepository eventRepository;

    public List<String> generateSuggestionsForUser(String username) {
        List<String> suggestions = new ArrayList<>();
        
        // Get user's past events
        List<Event> userEvents = eventRepository.findByCustomerUsername(username);
        
        // Analyze user preferences
        Map<String, Integer> eventTypeCount = new HashMap<>();
        Map<String, Integer> venueCount = new HashMap<>();
        
        for (Event event : userEvents) {
            eventTypeCount.put(event.getEventType(), 
                eventTypeCount.getOrDefault(event.getEventType(), 0) + 1);
            venueCount.put(event.getVenue(), 
                venueCount.getOrDefault(event.getVenue(), 0) + 1);
        }
        
        // Generate personalized suggestions
        if (!userEvents.isEmpty()) {
            // Most preferred package
            String preferredPackage = eventTypeCount.entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey)
                .orElse("Gold");
            
            suggestions.add("🎯 Based on your history, you prefer the " + preferredPackage + 
                " package. Consider booking it for your next event!");
            
            // Venue suggestion
            if (!venueCount.isEmpty()) {
                String preferredVenue = venueCount.entrySet().stream()
                    .max(Map.Entry.comparingByValue())
                    .map(Map.Entry::getKey)
                    .orElse("");
                if (!preferredVenue.isEmpty()) {
                    suggestions.add("📍 You've enjoyed " + preferredVenue + 
                        " before. It's available for upcoming dates!");
                }
            }
        }
        
        // Seasonal suggestions
        Month currentMonth = LocalDate.now().getMonth();
        addSeasonalSuggestions(suggestions, currentMonth);
        
        // Popular packages
        suggestions.add("⭐ Our Gold package is trending this month with premium decorations and catering!");
        suggestions.add("💎 Platinum package includes live entertainment and photography - perfect for special occasions!");
        
        // Upcoming occasions
        addUpcomingOccasionSuggestions(suggestions);
        
        // Budget-friendly options
        if (userEvents.isEmpty() || userEvents.size() < 2) {
            suggestions.add("💰 New to event planning? Try our Silver package - great value for money!");
        }
        
        // Service recommendations
        suggestions.add("🎵 Add DJ services to make your event more memorable!");
        suggestions.add("📸 Professional photography packages available - capture every moment!");
        suggestions.add("🍰 Custom catering menus available for dietary preferences!");
        
        return suggestions;
    }
    
    private void addSeasonalSuggestions(List<String> suggestions, Month month) {
        switch (month) {
            case DECEMBER:
            case JANUARY:
                suggestions.add("🎄 Winter season special: Book now for New Year parties and winter weddings!");
                break;
            case FEBRUARY:
                suggestions.add("💝 Valentine's Day special events - romantic dinner setups available!");
                break;
            case MARCH:
            case APRIL:
                suggestions.add("🌸 Spring season perfect for outdoor events and garden parties!");
                break;
            case MAY:
            case JUNE:
                suggestions.add("☀️ Summer weddings are popular! Book early to secure your preferred date!");
                break;
            case JULY:
            case AUGUST:
                suggestions.add("🌧️ Monsoon special: Indoor venues with beautiful ambiance available!");
                break;
            case SEPTEMBER:
            case OCTOBER:
                suggestions.add("🎉 Festival season! Perfect time for celebrations and corporate events!");
                break;
            case NOVEMBER:
                suggestions.add("🪔 Diwali and holiday season approaching - book your celebration now!");
                break;
        }
    }
    
    private void addUpcomingOccasionSuggestions(List<String> suggestions) {
        LocalDate today = LocalDate.now();
        Month currentMonth = today.getMonth();
        
        // Birthday reminder
        suggestions.add("🎂 Planning a birthday? Book 2-3 weeks in advance for best availability!");
        
        // Wedding season
        if (currentMonth == Month.NOVEMBER || currentMonth == Month.DECEMBER || 
            currentMonth == Month.JANUARY || currentMonth == Month.FEBRUARY) {
            suggestions.add("💒 Wedding season is here! Our Platinum package is perfect for your big day!");
        }
        
        // Corporate events
        if (currentMonth == Month.DECEMBER || currentMonth == Month.MARCH) {
            suggestions.add("🏢 Corporate year-end parties? We offer special packages for office events!");
        }
    }
}
