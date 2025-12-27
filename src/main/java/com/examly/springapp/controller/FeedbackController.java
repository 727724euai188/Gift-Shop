package com.examly.springapp.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/feedback")
public class FeedbackController {

    @GetMapping("/{id}")
    public ResponseEntity<String> getFeedback(@PathVariable Long id) {
        return ResponseEntity.ok("Feedback " + id);
    }
}
