
<%@ page import="java.util.List" %>
<%@ page import="com.oldage.portal.model.VisitRequest" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Admin Dashboard</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>

<header>
    <h1>Old-Age Home Volunteer Portal</h1>
    <p>Administrator Dashboard</p>
</header>

<nav>
    <a href="adminRequests">Dashboard</a>
    <a href="adminLogout">Logout</a>
</nav>

<div class="container">

    <h2>Manage Visit Requests</h2>
    <p>Review volunteer requests and update their status.</p>

    <%
        List<VisitRequest> requests =
            (List<VisitRequest>) request.getAttribute("requests");

        if (requests != null && !requests.isEmpty()) {
            for (VisitRequest r : requests) {
    %>

    <div class="card">

        <h3>Request ID: <%= r.getRequestId() %></h3>

        <p><strong>Volunteer ID:</strong> <%= r.getVolunteerId() %></p>
        <p><strong>Home ID:</strong> <%= r.getHomeId() %></p>
        <p><strong>Visit Date:</strong> <%= r.getVisitDate() %></p>
        <p><strong>Visit Time:</strong> <%= r.getVisitTime() %></p>
        <p><strong>Activity:</strong> <%= r.getActivity() %></p>

        <p>
            <strong>Status:</strong>
            <span class="success"><%= r.getStatus() %></span>
        </p>

        <% if ("Pending".equals(r.getStatus())) { %>

        <form action="adminRequests" method="post">

            <input type="hidden" name="requestId"
                   value="<%= r.getRequestId() %>">

            <button type="submit" name="status"
                    value="Approved">Approve</button>

            <button type="submit" name="status"
                    value="Rejected">Reject</button>

        </form>

        <% } %>

    </div>

    <%
            }
        } else {
    %>

    <p>No visit requests found.</p>

    <%
        }
    %>

</div>

<footer>
    <p>Old-Age Home Volunteer Coordination Portal</p>
</footer>

</body>
</html>
