package com.eventplanner.eventplanner.service;

import com.eventplanner.eventplanner.model.Booking;
import com.eventplanner.eventplanner.repository.BookingRepository;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class BookingService {

    @Autowired
    private BookingRepository bookingRepository;

    public List<Booking> getAllBookings() {
        return bookingRepository.findAll();
    }
}
