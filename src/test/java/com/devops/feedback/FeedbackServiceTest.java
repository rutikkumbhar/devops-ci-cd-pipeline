package com.devops.feedback;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class FeedbackServiceTest {

    private FeedbackService service;

    @BeforeEach
    void setUp() {
        service = new FeedbackService();
    }

    // Test 1: Valid feedback
    @Test
    void testValidFeedback() {

        Feedback feedback = new Feedback(
                "Rutik Kumbhar",
                "student@example.com",
                "DevOps",
                5,
                "Excellent course"
        );

        assertTrue(service.submitFeedback(feedback));
        assertEquals(2, service.getFeedbackCount());
    }

    // Test 2: Empty student name
    @Test
    void testEmptyName() {

        Feedback feedback = new Feedback(
                "",
                "student@example.com",
                "DevOps",
                5,
                "Good course"
        );

        assertFalse(service.submitFeedback(feedback));
        assertEquals(0, service.getFeedbackCount());
    }

    // Test 3: Invalid email
    @Test
    void testInvalidEmail() {

        Feedback feedback = new Feedback(
                "Student",
                "invalid-email",
                "DevOps",
                4,
                "Good course"
        );

        assertFalse(service.submitFeedback(feedback));
    }

    // Test 4: Invalid rating
    @Test
    void testInvalidRating() {

        Feedback feedback = new Feedback(
                "Student",
                "student@example.com",
                "DevOps",
                6,
                "Good course"
        );

        assertFalse(service.submitFeedback(feedback));
    }

    // Test 5: Empty feedback message
    @Test
    void testEmptyMessage() {

        Feedback feedback = new Feedback(
                "Student",
                "student@example.com",
                "DevOps",
                5,
                ""
        );

        assertFalse(service.submitFeedback(feedback));
    }

    // Test 6: Null feedback
    @Test
    void testNullFeedback() {

        assertFalse(service.submitFeedback(null));
    }

    // Test 7: Multiple feedback submissions
    @Test
    void testMultipleFeedback() {

        Feedback first = new Feedback(
                "Student One",
                "one@example.com",
                "DevOps",
                5,
                "Excellent"
        );

        Feedback second = new Feedback(
                "Student Two",
                "two@example.com",
                "AWS Cloud",
                4,
                "Very Good"
        );

        assertTrue(service.submitFeedback(first));
        assertTrue(service.submitFeedback(second));

        assertEquals(2, service.getFeedbackCount());
        assertEquals(2, service.getAllFeedback().size());
    }
}
