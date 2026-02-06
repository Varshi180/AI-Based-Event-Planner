package com.eventplanner.eventplanner.service;

import com.sendgrid.*;
import com.sendgrid.helpers.mail.Mail;
import com.sendgrid.helpers.mail.objects.Content;
import com.sendgrid.helpers.mail.objects.Email;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.io.IOException;

@Service
public class SendGridEmailService {

    @Value("${sendgrid.api.key:}")
    private String sendGridApiKey;

    @Value("${sendgrid.from.email:noreply@eventplanner.com}")
    private String fromEmail;

    @Value("${sendgrid.enabled:false}")
    private boolean enabled;
    
    @Value("${email.demo.mode:true}")
    private boolean demoMode;
    
    @Value("${email.demo.show.details:true}")
    private boolean showDetails;

    public void sendPaymentConfirmation(String toEmail, String username, String eventName, 
                                       String transactionId, Double amount) {
        if (demoMode || !enabled || sendGridApiKey.equals("DEMO_MODE_NO_REAL_KEY_NEEDED")) {
            System.out.println("\n" + "=".repeat(60));
            System.out.println("📧 [PROJECT DEMO] PAYMENT CONFIRMATION EMAIL");
            System.out.println("=".repeat(60));
            System.out.println("📤 To: " + toEmail);
            System.out.println("👤 Customer: " + username);
            System.out.println("🎉 Event: " + eventName);
            System.out.println("💳 Transaction ID: " + transactionId);
            System.out.println("💰 Amount: ₹" + amount);
            System.out.println("✅ Status: Payment Successful");
            System.out.println("📅 Date: " + java.time.LocalDateTime.now());
            if (showDetails) {
                System.out.println("\n📋 Email Content Preview:");
                System.out.println("Subject: Payment Confirmation - " + eventName);
                System.out.println("Dear " + username + ",");
                System.out.println("Your payment of ₹" + amount + " has been confirmed.");
                System.out.println("Transaction ID: " + transactionId);
                System.out.println("Event: " + eventName);
                System.out.println("Thank you for choosing EventPlanner!");
            }
            System.out.println("=".repeat(60) + "\n");
            return;
        }

        String subject = "Payment Successful - " + eventName;
        String body = "Dear " + username + ",\n\n" +
                     "Your payment has been processed successfully!\n\n" +
                     "Payment Details:\n" +
                     "Transaction ID: " + transactionId + "\n" +
                     "Event Name: " + eventName + "\n" +
                     "Amount Paid: ₹" + amount + "\n\n" +
                     "Your booking is now confirmed. Our team will contact you shortly.\n\n" +
                     "Thank you for your payment!\n\n" +
                     "Best regards,\n" +
                     "EventPlanner Team";

        sendEmail(toEmail, subject, body);
    }

    public void sendAdminNotification(String eventName, String username, Double amount) {
        if (demoMode || !enabled || sendGridApiKey.equals("DEMO_MODE_NO_REAL_KEY_NEEDED")) {
            System.out.println("\n" + "=".repeat(60));
            System.out.println("📧 [PROJECT DEMO] ADMIN NOTIFICATION EMAIL");
            System.out.println("=".repeat(60));
            System.out.println("📤 To: admin@eventplanner.com");
            System.out.println("🔔 Alert: New Payment Received");
            System.out.println("👤 Customer: " + username);
            System.out.println("🎉 Event: " + eventName);
            System.out.println("💰 Amount: ₹" + amount);
            System.out.println("⏰ Time: " + java.time.LocalDateTime.now());
            if (showDetails) {
                System.out.println("\n📋 Admin Email Content:");
                System.out.println("Subject: New Payment - " + eventName);
                System.out.println("A new payment has been received:");
                System.out.println("Customer: " + username);
                System.out.println("Event: " + eventName);
                System.out.println("Amount: ₹" + amount);
                System.out.println("Please review the booking in admin dashboard.");
            }
            System.out.println("=".repeat(60) + "\n");
            return;
        }

        String subject = "New Booking Alert - " + eventName;
        String body = "New booking received!\n\n" +
                     "Customer: " + username + "\n" +
                     "Event: " + eventName + "\n" +
                     "Amount: ₹" + amount + "\n\n" +
                     "Please review and approve the booking.";

        sendEmail("admin@eventplanner.com", subject, body);
    }

    private void sendEmail(String toEmail, String subject, String body) {
        Email from = new Email(fromEmail);
        Email to = new Email(toEmail);
        Content content = new Content("text/plain", body);
        Mail mail = new Mail(from, subject, to, content);

        SendGrid sg = new SendGrid(sendGridApiKey);
        Request request = new Request();

        try {
            request.setMethod(Method.POST);
            request.setEndpoint("mail/send");
            request.setBody(mail.build());
            Response response = sg.api(request);
            
            if (response.getStatusCode() >= 200 && response.getStatusCode() < 300) {
                System.out.println("✅ Email sent successfully to: " + toEmail);
            } else {
                System.err.println("❌ Failed to send email. Status: " + response.getStatusCode());
            }
        } catch (IOException ex) {
            System.err.println("❌ Error sending email: " + ex.getMessage());
        }
    }
}
