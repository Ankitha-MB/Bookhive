package com.bookhive.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

import java.util.Map;

@RestController
@RequestMapping("/api/external")
public class ExternalBooksController {

    private final RestTemplate restTemplate = new RestTemplate();
    private final String GOOGLE_BASE = "https://www.googleapis.com/books/v1/volumes";

    // Search by query (genre/keyword). Example: /api/external/search?query=comics
    @GetMapping("/search")
    public ResponseEntity<?> search(@RequestParam("query") String query,
                                    @RequestParam(value = "maxResults", defaultValue = "24") int maxResults) {
        try {
            String url = GOOGLE_BASE + "?q=" + java.net.URLEncoder.encode(query, "UTF-8")
                    + "&printType=books&maxResults=" + maxResults;
            Map response = restTemplate.getForObject(url, Map.class);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.status(500).body(Map.of("error", e.getMessage()));
        }
    }

    // Get volume details by id. Example: /api/external/volume/zyTCAlFPjgYC
    @GetMapping("/volume/{id}")
    public ResponseEntity<?> volume(@PathVariable String id) {
        try {
            String url = GOOGLE_BASE + "/" + java.net.URLEncoder.encode(id, "UTF-8");
            Map response = restTemplate.getForObject(url, Map.class);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.status(500).body(Map.of("error", e.getMessage()));
        }
    }
}
