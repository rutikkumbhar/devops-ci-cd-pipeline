<%@ page contentType="text/html;charset=UTF-8" %>

<!DOCTYPE html>
<html lang="en">

<head>
    <meta charset="UTF-8">

    <meta name="viewport"
          content="width=device-width, initial-scale=1.0">

    <title>Submit Feedback</title>

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/style.css">
</head>

<body>

    <header class="navbar">
        <div class="brand">Student Feedback Portal</div>
        <span class="version">Version 1.0.0</span>
    </header>

    <main class="container">

        <section class="form-card">

            <h1>Student Feedback Form</h1>

            <p>Please share your learning experience.</p>

            <div class="error">${requestScope.error}</div>

            <form action="${pageContext.request.contextPath}/feedback"
                  method="POST">

                <label for="name">Student Name</label>

                <input type="text"
                       id="name"
                       name="name"
                       placeholder="Enter your full name"
                       required>

                <label for="email">Email Address</label>

                <input type="email"
                       id="email"
                       name="email"
                       placeholder="Enter your email address"
                       required>

                <label for="course">Course Name</label>

                <select id="course" name="course" required>

                    <option value="">Select your course</option>
                    <option value="DevOps">DevOps</option>
                    <option value="AWS Cloud">AWS Cloud</option>
                    <option value="Java">Java</option>
                    <option value="Linux">Linux</option>
                    <option value="Networking">Networking</option>
                    <option value="Other">Other</option>

                </select>

                <label for="rating">Course Rating</label>

                <select id="rating" name="rating" required>

                    <option value="">Select rating</option>
                    <option value="5">5 - Excellent</option>
                    <option value="4">4 - Very Good</option>
                    <option value="3">3 - Good</option>
                    <option value="2">2 - Average</option>
                    <option value="1">1 - Poor</option>

                </select>

                <label for="message">Your Feedback</label>

                <textarea id="message"
                          name="message"
                          rows="5"
                          placeholder="Write your feedback here..."
                          required></textarea>

                <button type="submit" class="btn">
                    Submit Feedback
                </button>

                <a class="back-link"
                   href="${pageContext.request.contextPath}/">
                    Back to Home
                </a>

            </form>

        </section>

    </main>

    <footer>
        Developed by Rutik Kumbhar |
        DevOps Internship Project
    </footer>

</body>

</html>
