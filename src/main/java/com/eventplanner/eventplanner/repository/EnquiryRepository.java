package com.eventplanner.eventplanner.repository;

import com.eventplanner.eventplanner.model.Enquiry;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EnquiryRepository extends JpaRepository<Enquiry, Long> {
    // Fetch all enquiries for a given email (for customer to view replies)
    List<Enquiry> findByEmail(String email);
}
