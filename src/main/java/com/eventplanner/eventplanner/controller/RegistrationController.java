package com.eventplanner.eventplanner.controller;

import com.eventplanner.eventplanner.model.User;
import com.eventplanner.eventplanner.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

/**
 * Handles user registration for customers (public) and admins (separate/hidden).
 */
@Controller
public class RegistrationController {

    @Autowired
    private UserService userService;

    // --- CUSTOMER REGISTRATION FORM (PUBLIC: /register) ---

    @GetMapping("/register")
    public String showRegistrationForm(Model model) {
        model.addAttribute("user", new User());
        return "register"; // Show the customer registration form
    }

    /**
     * Register as CUSTOMER - always sets role to CUSTOMER, ignores any incoming value!
     */
    @PostMapping("/register")
    public String registerUser(@ModelAttribute User user, Model model) {
        try {
            user.setRole(User.Role.CUSTOMER); // Force customer role for public registration
            userService.registerUser(user);
            return "redirect:/login?registered";
        } catch (Exception e) {
            model.addAttribute("error", e.getMessage());
            return "register";
        }
    }

    // --- ADMIN REGISTRATION FORM (SECRET/LIMITED: /admin/register) ---

    @GetMapping("/admin/register")
    public String showAdminRegistrationForm(Model model) {
        model.addAttribute("user", new User());
        return "admin-register"; // Show the admin registration form (separate .html)
    }
    
    /**
     * Register as ADMIN - always sets role to ADMIN.
     * Only accessible by URL - do not share this link publicly.
     */
    @PostMapping("/admin/register")
    public String registerAdmin(@ModelAttribute User user, Model model) {
        try {
            user.setRole(User.Role.ADMIN); // Force admin role for this registration
            userService.registerUser(user);
            return "redirect:/login?registered";
        } catch (Exception e) {
            model.addAttribute("error", e.getMessage());
            return "admin-register";
        }
    }
}
