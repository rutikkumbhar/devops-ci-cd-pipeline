<%@ page contentType="text/html;charset=UTF-8" %>

<!DOCTYPE html>
<html lang="en">

<head>
    <meta charset="UTF-8">

    <meta name="viewport"
          content="width=device-width, initial-scale=1.0">

    <title>Student Feedback Portal</title>

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/style.css">
</head>

<body>

    <header class="navbar">
        <div class="brand">
            Student Feedback Portal
        </div>

        <span class="version">Version 1.0.0</span>
    </header>

    <main class="container">

        <section class="hero">

            <span class="tag">DevOps CI/CD Project</span>

            <h1>Student Feedback Portal</h1>

            <p>
                Share your learning experience and help
                us improve the quality of education.
            </p>

            <a class="btn"
               href="${pageContext.request.contextPath}/feedback">
                Submit Feedback
            </a>

        </section>

        <section class="features">

            <div class="feature-card">
                <h3>Easy Submission</h3>
                <p>Submit your course feedback quickly.</p>
            </div>

            <div class="feature-card">
                <h3>Quality Improvement</h3>
                <p>Help improve the learning experience.</p>
            </div>

            <div class="feature-card">
                <h3>CI/CD Automation</h3>
                <p>Powered by modern DevOps practices.</p>
            </div>

        </section>

        <section class="technology">

            <h2>Technology Stack</h2>

            <p>
                AWS EC2 | Java | Git | Maven |
                Jenkins | Apache Tomcat
            </p>

        </section>

    </main>

    <footer>
        Developed by Rutik Kumbhar |
        DevOps Internship Project
    </footer>

</body>

</html>
