<%@ page contentType="text/html;charset=UTF-8" %>

<!DOCTYPE html>
<html lang="en">

<head>
    <meta charset="UTF-8">

    <meta name="viewport"
          content="width=device-width, initial-scale=1.0">

    <title>Feedback Submitted</title>

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/style.css">
</head>

<body>

    <header class="navbar">
        <div class="brand">Student Feedback Portal</div>
        <span class="version">Version 1.0.0</span>
    </header>

    <main class="container">

        <section class="success-card">

            <div class="success-icon">&#10003;</div>

            <h1>Feedback Submitted Successfully!</h1>

            <p>
                Thank you for sharing your valuable feedback.
            </p>

            <p>
                Your feedback helps us improve the
                quality of education and learning experience.
            </p>

            <div class="action-buttons">

                <a class="btn"
                   href="${pageContext.request.contextPath}/">
                    Back to Home
                </a>

                <a class="btn secondary-btn"
                   href="${pageContext.request.contextPath}/feedback">
                    Submit Another Feedback
                </a>

            </div>

        </section>

    </main>

    <footer>
        Developed by Rutik Kumbhar |
        DevOps Internship Project
    </footer>

</body>

</html>
