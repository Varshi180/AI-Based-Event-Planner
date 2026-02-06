package com.eventplanner.eventplanner.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    @Autowired(required = false)
    private JavaMailSender mailSender;

    @Value("${mail.enabled:false}")
    private boolean mailEnabled;

    public void sendBookingConfirmation(String toEmail, String username, String eventName, String eventDate) {
        if (!mailEnabled || mailSender == null) {
            System.out.println("📧 [DEMO] Email would be sent to: " + toEmail);
            System.out.println("Subject: Booking Confirmation - " + eventName);
            return;
        }

        try {
            SimpleMailMessage message = new SimpleMailMessage();
            message.setTo(toEmail);
            message.setSubject("Booking Confirmation - " + eventName);
            message.setText(
                "Dear " + username + ",\n\n" +
                "Your event booking has been confirmed!\n\n" +
                "Event Details:\n" +
                "Event Name: " + eventName + "\n" +
                "Event Date: " + eventDate + "\n\n" +
                "Please proceed with the payment to complete your booking.\n\n" +
                "Thank you for choosing EventPlanner!\n\n" +
                "Best regards,\n" +
                "EventPlanner Team"
            );
            mailSender.send(message);
        } catch (Exception e) {
            System.err.println("Failed to send email: " + e.getMessage());
        }
    }

    public void sendPaymentConfirmation(String toEmail, String username, String eventName, 
                                       String transactionId, Double amount) {
        if (!mailEnabled || mailSender == null) {
            System.out.println("📧 [DEMO] Payment confirmation email would be sent to: " + toEmail);
            System.out.println("Transaction ID: " + transactionId + " | Amount: ₹" + amount);
            return;
        }

        try {
            SimpleMailMessage message = new SimpleMailMessage();
            message.setTo(toEmail);
            message.setSubject("Payment Successful - " + eventName);
            message.setText(
                "Dear " + username + ",\n\n" +
                "Your payment has been processed successfully!\n\n" +
                "Payment Details:\n" +
                "Transaction ID: " + transactionId + "\n" +
                "Event Name: " + eventName + "\n" +
                "Amount Paid: ₹" + amount + "\n\n" +
                "Your booking is now confirmed. Our team will contact you shortly.\n\n" +
                "Thank you for your payment!\n\n" +
                "Best regards,\n" +
                "EventPlanner Team"
            );
            mailSender.send(message);
        } catch (Exception e) {
            System.err.println("Failed to send email: " + e.getMessage());
        }
    }

    public void sendAdminNotification(String eventName, String username, Double amount) {
        if (!mailEnabled || mailSender == null) {
            System.out.println("📧 [DEMO] Admin notification: New booking from " + username + 
                             " for " + eventName + " - ₹" + amount);
            return;
        }

        try {
            SimpleMailMessage message = new SimpleMailMessage();
            message.setTo("admin@eventplanner.com");
            message.setSubject("New Booking Alert - " + eventName);
            message.setText(
                "New booking received!\n\n" +
                "Customer: " + username + "\n" +
                "Event: " + eventName + "\n" +
                "Amount: ₹" + amount + "\n\n" +
                "Please review and approve the booking."
            );
            mailSender.send(message);
        } catch (Exception e) {
            System.err.println("Failed to send admin notification: " + e.getMessage());
        }
    }
}
