
<%@ page import="java.util.List" %>
<%@ page import="com.oldage.portal.model.VisitRequest" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>My Visit Requests</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>

<header>
    <h1>Old-Age Home Volunteer Portal</h1>
    <p>Your volunteering activities</p>
</header>

<nav>
    <a href="homes">Available Homes</a>
    <a href="visit-request.html">Request a Visit</a>
    <a href="myRequests">My Requests</a>
</nav>

<div class="container">

    <h2>My Visit Requests</h2>
    <p>Track the status of your submitted visit requests.</p>

    <%
        List<VisitRequest> requests =
            (List<VisitRequest>) request.getAttribute("requests");

        if (requests != null && !requests.isEmpty()) {
            for (VisitRequest r : requests) {
    %>

    <div class="card">

        <h3>Request ID: <%= r.getRequestId() %></h3>

        <p><strong>Home ID:</strong> <%= r.getHomeId() %></p>

        <p><strong>Visit Date:</strong> <%= r.getVisitDate() %></p>

        <p><strong>Visit Time:</strong> <%= r.getVisitTime() %></p>

        <p><strong>Activity:</strong> <%= r.getActivity() %></p>

        <p>
            <strong>Status:</strong>
            <span class="success"><%= r.getStatus() %></span>
        </p>

    </div>

    <%
            }
        } else {
    %>

    <div class="card">
        <p>You have not submitted any visit requests yet.</p>
        <a href="homes">Explore Available Homes</a>
    </div>

    <%
        }
    %>

</div>

<footer>
    <p>Old-Age Home Volunteer Coordination Portal</p>
</footer>

</body>
</html>
