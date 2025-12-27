package com.examly.springapp.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/ratings")
public class RatingController {

    @GetMapping("/{id}")
    public ResponseEntity<String> getRating(@PathVariable Long id) {
        return ResponseEntity.ok("Rating " + id);
    }
}

