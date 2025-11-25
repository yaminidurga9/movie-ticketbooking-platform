package com.example.demo;

import jakarta.servlet.http.HttpSession;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.concurrent.ConcurrentHashMap;
import java.util.Map;

@Controller
public class AuthController {

    // Temporary in-memory storage for users (email -> password)
    private Map<String, String> users = new ConcurrentHashMap<>();

    @GetMapping("/login")
    public String loginPage() {
        return "login"; // your login.html template
    }

    // Manual Sign Up
    @PostMapping("/signup")
    public String signup(@RequestParam String email,
                         @RequestParam String password,
                         Model model) {
        if (users.containsKey(email)) {
            model.addAttribute("error", "Email already registered!");
            return "login";
        }
        users.put(email, password); // store new user
        model.addAttribute("message", "Signup successful! Please login.");
        return "login"; // redirect back to login page
    }

    // Manual Sign In
    @PostMapping("/signin")
    public String signin(@RequestParam String email,
                         @RequestParam String password,
                         HttpSession session,
                         Model model) {
        if (!users.containsKey(email) || !users.get(email).equals(password)) {
            model.addAttribute("error", "Invalid email or password!");
            return "login";
        }
        session.setAttribute("email", email); // store email in session
        return "redirect:/movies"; // redirect to movies page
    }

    // Google login success
    @GetMapping("/loginSuccess")
    public String loginSuccess(@AuthenticationPrincipal OAuth2User principal,
                               HttpSession session) {
        if (principal != null) {
            session.setAttribute("email", principal.getAttribute("email"));
        }
       
        return "redirect:/movies";
// redirect to movies page
    }
}
