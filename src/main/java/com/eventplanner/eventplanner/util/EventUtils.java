package com.eventplanner.eventplanner.util;

import com.eventplanner.eventplanner.model.Event;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class EventUtils {
    
    public static boolean isEventCompleted(Event event) {
        if (event == null || event.getEventDate() == null) {
            return false;
        }
        
        try {
            LocalDate eventDate = LocalDate.parse(event.getEventDate(), 
                DateTimeFormatter.ofPattern("yyyy-MM-dd"));
            LocalDate today = LocalDate.now();
            
            // Event is completed only if:
            // 1. Date has passed (is before today)
            // 2. Status is PAID (payment completed)
            return eventDate.isBefore(today) && "PAID".equals(event.getStatus());
        } catch (Exception e) {
            return false;
        }
    }
    
    public static boolean canWriteReview(Event event) {
        // Can write review if event is completed and not already reviewed
        return isEventCompleted(event) && !"REVIEWED".equals(event.getStatus());
    }
}
