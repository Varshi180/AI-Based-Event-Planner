package com.eventplanner.eventplanner.controller;

import com.eventplanner.eventplanner.service.AISuggestionsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
public class AISuggestionsController {

    @Autowired
    private AISuggestionsService aiSuggestionsService;

    @GetMapping("/ai-suggestions")
    public String showAISuggestions(Authentication authentication, Model model) {
        String username = authentication.getName();
        
        List<String> suggestions = aiSuggestionsService.generateSuggestionsForUser(username);
        
        model.addAttribute("username", username);
        model.addAttribute("suggestions", suggestions);
        
        return "ai-suggestions";
    }
}
