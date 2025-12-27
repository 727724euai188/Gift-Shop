package com.examly.springapp.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.examly.springapp.model.Feedback;

@Service
public class FeedbackServiceImpl implements FeedbackService {

    private List<Feedback> feedbacks = new ArrayList<>();

    @Override
    public Feedback addFeedback(Feedback feedback) {
        feedback.setFeedbackId(1L);
        feedbacks.add(feedback);
        return feedback;
    }

    @Override
    public List<Feedback> getAllFeedbacks() {
        return feedbacks;
    }

    @Override
    public Feedback getFeedbackById(Long id) {
        if (feedbacks.isEmpty()) return null;
        return feedbacks.get(0);
    }
}
