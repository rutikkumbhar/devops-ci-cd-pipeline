package com.devops.feedback;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/feedback")
public class FeedbackServlet extends HttpServlet {

    private final FeedbackService feedbackService =
            new FeedbackService();

    // Display feedback form
    @Override
    protected void doGet(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        request.getRequestDispatcher("/feedback.jsp")
                .forward(request, response);
    }

    // Process submitted feedback
    @Override
    protected void doPost(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String course = request.getParameter("course");
        String message = request.getParameter("message");

        int rating;

        try {
            rating = Integer.parseInt(
                    request.getParameter("rating"));
        } catch (NumberFormatException e) {
            rating = 0;
        }

        Feedback feedback = new Feedback(
                name, email, course, rating, message);

        boolean success =
                feedbackService.submitFeedback(feedback);

        if (success) {

            response.sendRedirect(
                    request.getContextPath() + "/success.jsp");

        } else {

            response.setStatus(
                    HttpServletResponse.SC_BAD_REQUEST);

            request.setAttribute(
                    "error",
                    "Please enter valid feedback details.");

            request.getRequestDispatcher("/feedback.jsp")
                    .forward(request, response);
        }
    }
}
