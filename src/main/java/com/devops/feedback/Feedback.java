package com.devops.feedback;

public class Feedback {

    private final String name;
    private final String email;
    private final String course;
    private final int rating;
    private final String message;

    // Constructor
    public Feedback(String name, String email,
                    String course, int rating,
                    String message) {

        this.name = name;
        this.email = email;
        this.course = course;
        this.rating = rating;
        this.message = message;
    }

    // Getter Methods
    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getCourse() {
        return course;
    }

    public int getRating() {
        return rating;
    }

    public String getMessage() {
        return message;
    }
}
