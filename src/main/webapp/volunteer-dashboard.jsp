
<%@ page import="com.oldage.portal.model.Volunteer" %>

<%
    response.setHeader("Cache-Control", "no-store, no-cache, must-revalidate");
    response.setHeader("Pragma", "no-cache");
    response.setDateHeader("Expires", 0);

    Volunteer volunteer =
        (Volunteer) session.getAttribute("volunteer");

    if (volunteer == null) {
        response.sendRedirect(request.getContextPath() + "/login.html");
        return;
    }

    String volunteerName = volunteer.getName();

    if (volunteerName == null) {
        volunteerName = "";
    }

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
    <meta name="viewport" content="width=device-width, initial-scale=1.0">

    <title>Volunteer Dashboard | ElderCare Connect</title>

    <link rel="stylesheet" href="<%= context %>/css/style.css">

    <style>
        .dashboard-header {
            display: flex;
            justify-content: space-between;
            align-items: center;
            flex-wrap: wrap;
            gap: 15px;
        }

        .nav-buttons {
            display: flex;
            gap: 12px;
            flex-wrap: wrap;
        }

        .nav-buttons a {
            display: inline-flex;
            align-items: center;
            justify-content: center;
            color: white;
            text-decoration: none;
            padding: 11px 20px;
            border: 2px solid white;
            border-radius: 7px;
            font-weight: bold;
        }

        .nav-buttons a.logout-btn {
            background: white;
            color: #176b4d;
            visibility: visible;
            opacity: 1;
        }

        .nav-buttons a.logout-btn:hover {
            background: #dcefe5;
            color: #125c40;
        }

        .dashboard-container {
            max-width: 1100px;
            margin: 45px auto;
            padding: 0 20px;
        }

        .welcome {
            background: white;
            padding: 35px;
            border-radius: 15px;
            margin-bottom: 30px;
        }

        .dashboard-cards {
            display: grid;
            grid-template-columns: repeat(auto-fit, minmax(220px, 1fr));
            gap: 22px;
        }

        .dashboard-card {
            background: white;
            padding: 28px;
            border-radius: 14px;
            box-shadow: 0 4px 15px rgba(0,0,0,0.05);
        }

        .dashboard-card h3 {
            margin-bottom: 14px;
        }

        .dashboard-card p {
            margin-bottom: 20px;
            line-height: 1.7;
        }

        .dashboard-card a {
            display: inline-block;
            background: #21865e;
            color: white;
            padding: 12px 19px;
            border-radius: 7px;
            text-decoration: none;
        }

        .dashboard-card a:hover {
            background: #125c40;
        }

        @media (max-width: 600px) {
            .dashboard-header {
                align-items: flex-start;
            }
        }
    </style>
</head>

<body>

<header class="dashboard-header">
    <h2>ElderCare Connect</h2>

    <nav class="nav-buttons">
        <a href="<%= context %>/index.html">Home</a>

        <a href="<%= context %>/volunteerLogout"
           class="logout-btn">Logout</a>
    </nav>
</header>

<main class="dashboard-container">

    <section class="welcome">
        <h1>Welcome, <%= volunteerName %>!</h1>

        <p>
            Thank you for joining ElderCare Connect.
            Your kindness can make a meaningful difference
            in the lives of elderly people.
        </p>
    </section>

    <h2>Your Volunteer Activities</h2>

    <section class="dashboard-cards">

        <div class="dashboard-card">
            <h3>Explore Old Age Homes</h3>
            <p>
                Discover homes and learn about their activities.
            </p>
            <a href="<%= context %>/homes">Explore Homes</a>
        </div>

        <div class="dashboard-card">
            <h3>Book a Visit</h3>
            <p>
                Choose a home and request a volunteer visit.
            </p>
            <a href="<%= context %>/visit-request.html">Book Now</a>
        </div>

        <div class="dashboard-card">
            <h3>My Visit Requests</h3>
            <p>
                View the status of your submitted requests.
            </p>
            <a href="<%= context %>/myRequests">View Requests</a>
        </div>

    </section>

</main>

<footer>
    <p>&copy; 2026 ElderCare Connect | Making a Difference Together</p>
</footer>

</body>
</html>
