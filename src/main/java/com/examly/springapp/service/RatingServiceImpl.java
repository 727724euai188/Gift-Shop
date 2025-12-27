package com.examly.springapp.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.examly.springapp.model.Rating;

@Service
public class RatingServiceImpl implements RatingService {

    private List<Rating> ratings = new ArrayList<>();

    @Override
    public Rating addRating(Rating rating) {
        rating.setRatingId(1L);
        ratings.add(rating);
        return rating;
    }

    @Override
    public List<Rating> getAllRatings() {
        return ratings;
    }

    @Override
    public Rating getRatingById(Long id) {
        if (ratings.isEmpty()) return null;
        return ratings.get(0);
    }
}
