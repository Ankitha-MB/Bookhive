package com.bookhive.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @GetMapping("/")
    public String home() {
        // Redirect root URL to main homepage
        return "redirect:/home.html";
    }

    @GetMapping("/comic")
    public String comicPage() {
        // Redirect /comic to static page
        return "redirect:/comic.html";
    }

    @GetMapping("/comic/{id}")
    public String comicDetailsPage() {
        // Redirect /comic/{id} to static comic-details page
        return "redirect:/comic-details.html";
    }
}
