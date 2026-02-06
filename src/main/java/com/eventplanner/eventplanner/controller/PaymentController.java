package com.eventplanner.eventplanner.controller;

import com.eventplanner.eventplanner.model.Event;
import com.eventplanner.eventplanner.model.Payment;
import com.eventplanner.eventplanner.model.User;
import com.eventplanner.eventplanner.repository.EventRepository;
import com.eventplanner.eventplanner.repository.PaymentRepository;
import com.eventplanner.eventplanner.repository.UserRepository;
import com.eventplanner.eventplanner.service.EmailService;
import com.eventplanner.eventplanner.service.SendGridEmailService;
import com.eventplanner.eventplanner.service.RazorpayService;
import java.time.LocalDateTime;
import java.util.Optional;
import java.util.UUID;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class PaymentController {

    @Autowired
    private PaymentRepository paymentRepo;
    
    @Autowired
    private EventRepository eventRepo;
    
    @Autowired
    private UserRepository userRepo;
    
    @Autowired
    private EmailService emailService;
    
    @Autowired
    private SendGridEmailService sendGridEmailService;
    
    @Autowired
    private RazorpayService razorpayService;

    @GetMapping("/payment")
    public String showPaymentPage(@RequestParam Long eventId, 
                                  Authentication authentication, 
                                  Model model) {
        String username = authentication.getName();
        Optional<Event> eventOpt = eventRepo.findById(eventId);
        Optional<User> userOpt = userRepo.findByUsername(username);
        
        if (eventOpt.isEmpty() || userOpt.isEmpty()) {
            return "redirect:/customer/dashboard?error=invalid";
        }
        
        Event event = eventOpt.get();
        User user = userOpt.get();
        
        // Check if event is approved by admin
        if (!"APPROVED".equals(event.getStatus())) {
            return "redirect:/customer/dashboard?error=not_approved";
        }
        
        // Calculate amount based on event type (demo pricing)
        Double amount = calculateEventAmount(event.getEventType());
        
        // Create Razorpay order
        try {
            com.razorpay.Order razorpayOrder = razorpayService.createOrder(amount, "receipt_" + eventId);
            model.addAttribute("razorpayOrderId", razorpayOrder.get("id"));
            model.addAttribute("razorpayKeyId", razorpayService.getKeyId());
        } catch (Exception e) {
            System.err.println("Razorpay order creation failed: " + e.getMessage());
            model.addAttribute("razorpayOrderId", "");
            model.addAttribute("razorpayKeyId", razorpayService.getKeyId());
        }
        
        model.addAttribute("event", event);
        model.addAttribute("user", user);
        model.addAttribute("amount", amount);
        return "payment";
    }

    @PostMapping("/payment/razorpay/success")
    public String handleRazorpaySuccess(@RequestParam Long eventId,
                                       @RequestParam String razorpayPaymentId,
                                       @RequestParam String razorpayOrderId,
                                       @RequestParam String razorpaySignature,
                                       Authentication authentication,
                                       Model model) {
        String username = authentication.getName();
        Optional<Event> eventOpt = eventRepo.findById(eventId);
        Optional<User> userOpt = userRepo.findByUsername(username);
        
        if (eventOpt.isEmpty() || userOpt.isEmpty()) {
            return "redirect:/customer/dashboard?error=payment_failed";
        }
        
        Event event = eventOpt.get();
        User user = userOpt.get();
        Double amount = calculateEventAmount(event.getEventType());
        
        // Create payment record
        Payment payment = new Payment();
        payment.setEventId(eventId);
        payment.setUserId(user.getId());
        payment.setUsername(username);
        payment.setEventName(event.getEventName());
        payment.setAmount(amount);
        payment.setPaymentMethod("Razorpay");
        payment.setTransactionId(razorpayPaymentId); // Use Razorpay payment ID
        payment.setStatus("SUCCESS");
        payment.setCreatedAt(LocalDateTime.now());
        paymentRepo.save(payment);
        
        // Update event status to PAID
        event.setStatus("PAID");
        eventRepo.save(event);
        
        // Email notifications disabled
        
        model.addAttribute("payment", payment);
        model.addAttribute("event", event);
        return "payment-success";
    }
    
    @PostMapping("/payment/process")
    public String processPayment(@RequestParam Long eventId,
                                 @RequestParam String paymentMethod,
                                 Authentication authentication,
                                 Model model) {
        String username = authentication.getName();
        Optional<Event> eventOpt = eventRepo.findById(eventId);
        Optional<User> userOpt = userRepo.findByUsername(username);
        
        if (eventOpt.isEmpty() || userOpt.isEmpty()) {
            return "redirect:/customer/dashboard?error=payment_failed";
        }
        
        Event event = eventOpt.get();
        User user = userOpt.get();
        Double amount = calculateEventAmount(event.getEventType());
        
        // Create payment record
        Payment payment = new Payment();
        payment.setEventId(eventId);
        payment.setUserId(user.getId());
        payment.setUsername(username);
        payment.setEventName(event.getEventName());
        payment.setAmount(amount);
        payment.setPaymentMethod(paymentMethod);
        payment.setTransactionId("TXN" + UUID.randomUUID().toString().substring(0, 12).toUpperCase());
        payment.setStatus("SUCCESS");
        payment.setCreatedAt(LocalDateTime.now());
        paymentRepo.save(payment);
        
        // Update event status to PAID
        event.setStatus("PAID");
        eventRepo.save(event);
        
        // Send email notifications
        emailService.sendPaymentConfirmation(user.getEmail(), username, 
                                            event.getEventName(), 
                                            payment.getTransactionId(), amount);
        emailService.sendAdminNotification(event.getEventName(), username, amount);
        
        model.addAttribute("payment", payment);
        model.addAttribute("event", event);
        return "payment-success";
    }

    @GetMapping("/admin/payments")
    public String allPayments(Model model) {
        model.addAttribute("payments", paymentRepo.findAll());
        return "admin-payments";
    }

    @GetMapping("/download/invoice")
    @ResponseBody
    public String downloadInvoice(@RequestParam Long paymentId) {
        Optional<Payment> paymentOpt = paymentRepo.findById(paymentId);
        if (paymentOpt.isEmpty()) {
            return "<h2>Invoice Not Found</h2>";
        }
        
        Payment payment = paymentOpt.get();
        return "<html><body style='font-family: Arial; padding: 20px;'>" +
               "<h2>INVOICE (Demo)</h2>" +
               "<hr>" +
               "<p><strong>Transaction ID:</strong> " + payment.getTransactionId() + "</p>" +
               "<p><strong>Customer:</strong> " + payment.getUsername() + "</p>" +
               "<p><strong>Event:</strong> " + payment.getEventName() + "</p>" +
               "<p><strong>Amount:</strong> ₹" + payment.getAmount() + "</p>" +
               "<p><strong>Payment Method:</strong> " + payment.getPaymentMethod() + "</p>" +
               "<p><strong>Status:</strong> " + payment.getStatus() + "</p>" +
               "<p><strong>Date:</strong> " + payment.getCreatedAt() + "</p>" +
               "<hr>" +
               "<p><em>This is a demo invoice for testing purposes only.</em></p>" +
               "</body></html>";
    }
    
    private Double calculateEventAmount(String eventType) {
        // Demo pricing based on event type
        return switch (eventType != null ? eventType.toLowerCase() : "") {
            case "wedding" -> 50000.0;
            case "birthday" -> 15000.0;
            case "corporate" -> 30000.0;
            case "conference" -> 40000.0;
            default -> 10000.0;
        };
    }
}
