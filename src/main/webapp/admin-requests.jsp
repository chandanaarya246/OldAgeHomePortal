
<%@ page import="java.util.List" %>
<%@ page import="com.oldage.portal.model.VisitRequest" %>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Admin Dashboard - ElderCare Connect</title>
    <link rel="stylesheet" href="css/admin.css">
</head>
<body>

<header class="navbar">
    <div class="logo">ElderCare Connect</div>
    <div class="admin-info">
        <span>Admin Dashboard</span>
        <a href="adminLogout">Logout</a>
    </div>
</header>

<main class="dashboard">

    <section class="welcome-section">
        <h1>Manage Visit Requests</h1>
        <p>Review volunteer requests and update their status.</p>
    </section>

    <section class="request-section">

        <div class="section-header">
            <h2>Visit Requests</h2>
            <p>Approve or reject volunteer visit requests.</p>
        </div>

        <%
            List<VisitRequest> requests =
                (List<VisitRequest>) request.getAttribute("requests");

            if (requests != null && !requests.isEmpty()) {
                for (VisitRequest r : requests) {
        %>

        <div class="stat-card" style="margin-bottom: 20px;">

            <h3>Request ID: <%= r.getRequestId() %></h3>

            <p>Volunteer ID: <%= r.getVolunteerId() %></p>
            <p>Home ID: <%= r.getHomeId() %></p>
            <p>Visit Date: <%= r.getVisitDate() %></p>
            <p>Visit Time: <%= r.getVisitTime() %></p>
            <p>Activity: <%= r.getActivity() %></p>

            <p>
                Status:
                <strong><%= r.getStatus() %></strong>
            </p>

            <% if ("Pending".equals(r.getStatus())) { %>

            <form action="adminRequests" method="post" class="actions">

                <input type="hidden" name="requestId"
                       value="<%= r.getRequestId() %>">

                <button type="submit" name="status"
                        value="Approved" class="btn approve-btn">
                    Approve
                </button>

                <button type="submit" name="status"
                        value="Rejected" class="btn reject-btn">
                    Reject
                </button>

            </form>

            <% } %>

        </div>

        <%
                }
            } else {
        %>

        <p class="empty-message">No visit requests found.</p>

        <%
            }
        %>

    </section>
</main>

<footer>
    <p>Old-Age Home Volunteer Coordination Portal</p>
</footer>

</body>
</html>
