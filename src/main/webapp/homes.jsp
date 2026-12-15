
<%@ page import="java.util.List" %>
<%@ page import="com.oldage.portal.model.OldAgeHome" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Available Old-Age Homes</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>

<header>
    <h1>Old-Age Home Volunteer Portal</h1>
    <p>Find a home and make a difference</p>
</header>

<nav>
    <a href="homes">Home</a>
    <a href="myRequests">My Requests</a>
    <a href="login.html">Login</a>
</nav>

<div class="container">

    <h2>Available Old-Age Homes</h2>
    <p>Explore the homes and choose where you would like to volunteer.</p>

    <%
        List<OldAgeHome> homes =
            (List<OldAgeHome>) request.getAttribute("homes");

        if (homes != null && !homes.isEmpty()) {
            for (OldAgeHome home : homes) {
    %>

        <div class="card">
            <h3><%= home.getHomeName() %></h3>

            <p>
                <strong>Address:</strong>
                <%= home.getAddress() %>
            </p>

            <p>
                <strong>Contact:</strong>
                <%= home.getContactNumber() %>
            </p>

            <p>
                <strong>Description:</strong>
                <%= home.getDescription() %>
            </p>

            <p style="margin-top: 15px;">
                <a href="visit-request.html">
                    <button type="button">Request a Visit</button>
                </a>
            </p>
        </div>

    <%
            }
        } else {
    %>

        <p class="error">No old-age homes available yet.</p>

    <%
        }
    %>

</div>

<footer>
    <p>Old-Age Home Volunteer Coordination Portal</p>
</footer>

</body>
</html>
