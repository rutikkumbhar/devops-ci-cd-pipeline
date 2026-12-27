package com.devops.feedback;

import java.util.List;
import java.util.ArrayList;

public class FeedbackService {

    // In-memory feedback storage
    private final List<Feedback> feedbackList =
            new ArrayList<>();

    // Validate feedback information
    public boolean isValidFeedback(Feedback feedback) {

        if (feedback == null) {
            return false;
        }

        return feedback.getName() != null
                && !feedback.getName().isBlank()

                && feedback.getEmail() != null
                && feedback.getEmail().contains("@")

                && feedback.getCourse() != null
                && !feedback.getCourse().isBlank()

                && feedback.getRating() >= 1
                && feedback.getRating() <= 5

                && feedback.getMessage() != null
                && !feedback.getMessage().isBlank();
    }

    // Submit feedback
    public synchronized boolean submitFeedback(
            Feedback feedback) {

        if (!isValidFeedback(feedback)) {
            return false;
        }

        feedbackList.add(feedback);

        return true;
    }

    // Return all submitted feedback
    public synchronized List<Feedback> getAllFeedback() {
        return new ArrayList<>(feedbackList);
    }

    // Return total feedback count
    public synchronized int getFeedbackCount() {
        return feedbackList.size();
    }
}
