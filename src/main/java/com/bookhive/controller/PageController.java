package com.bookhive.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PageController {

    // 🧭 This renders register.html from /templates
    @GetMapping("/register")
    public String showRegisterPage() {
        return "register";
    }

    // (Optional) Add login page too if needed later
    @GetMapping("/login")
    public String showLoginPage() {
        return "login";
    }
}
