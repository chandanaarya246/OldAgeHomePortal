
<%@ page import="com.oldage.portal.model.Volunteer" %>

<%
    response.setHeader("Cache-Control",
        "no-store, no-cache, must-revalidate");
    response.setHeader("Pragma", "no-cache");
    response.setDateHeader("Expires", 0);

    Volunteer volunteer =
        (Volunteer) session.getAttribute("volunteer");

    if (volunteer == null) {
        response.sendRedirect(
            request.getContextPath() + "/login.html"
        );
        return;
    }

    String volunteerName = volunteer.getName();

    // Escape the name before displaying user-provided data.
    volunteerName = volunteerName
        .replace("&", "&amp;")
        .replace("<", "&lt;")
        .replace(">", "&gt;")
        .replace("\"", "&quot;")
        .replace("'", "&#39;");

    String context = request.getContextPath();
%>

<!DOCTYPE html>
<html lang="en">

<head>
    <meta charset="UTF-8">
    <meta name="viewport"
          content="width=device-width, initial-scale=1.0">

    <title>Volunteer Dashboard</title>

    <link rel="stylesheet"
          href="<%= context %>/css/style.css">
</head>

<body>

<header>
    <h1>Old-Age Home Volunteer Portal</h1>
    <p>Your volunteering dashboard</p>
</header>

<nav>
    <a href="<%= context %>/volunteer-dashboard.jsp">
        Dashboard
    </a>

    <a href="<%= context %>/homes">
        Available Homes
    </a>

    <a href="<%= context %>/visit-request.html">
        Book a Visit
    </a>

    <a href="<%= context %>/myRequests">
        My Requests
    </a>

    <a href="<%= context %>/login.html">
        Login Page
    </a>
</nav>

<main class="container">

    <section class="form-container">

        <h2>Welcome, <%= volunteerName %>!</h2>

        <p>
            Thank you for volunteering.
            Choose an option below to continue.
        </p>

    </section>

    <section class="card">

        <h3>Explore Old-Age Homes</h3>

        <p>
            Browse available old-age homes and find
            opportunities to volunteer.
        </p>

        <a href="<%= context %>/homes">
            <button type="button">
                View Available Homes
            </button>
        </a>

    </section>

    <section class="card">

        <h3>Book a Visit</h3>

        <p>
            Submit a request to visit an old-age home
            and spend meaningful time with residents.
        </p>

        <a href="<%= context %>/visit-request.html">
            <button type="button">
                Request a Visit
            </button>
        </a>

    </section>

    <section class="card">

        <h3>Track Your Requests</h3>

        <p>
            Check whether your visit requests are
            pending, approved, or rejected.
        </p>

        <a href="<%= context %>/myRequests">
            <button type="button">
                View My Requests
            </button>
        </a>

    </section>

</main>

<footer>
    <p>
        &copy; 2026 Old-Age Home Volunteer Coordination Portal
    </p>
</footer>

</body>
</html>
