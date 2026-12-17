
<%@ page import="com.oldage.portal.model.Volunteer" %>
<%!
    private String escapeHtml(String value) {
        if (value == null) return "";
        return value.replace("&", "&amp;")
                    .replace("<", "&lt;")
                    .replace(">", "&gt;")
                    .replace("\"", "&quot;")
                    .replace("'", "&#39;");
    }
%>
<%
    Volunteer volunteer =
        (Volunteer) session.getAttribute("volunteer");

    if (volunteer == null) {
        response.sendRedirect(request.getContextPath() + "/login.html");
        return;
    }

    String volunteerName = escapeHtml(volunteer.getName());
%>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">

    <title>Volunteer Dashboard | ElderCare Connect</title>

    <style>
        * {
            margin: 0;
            padding: 0;
            box-sizing: border-box;
        }

        body {
            font-family: Arial, sans-serif;
            background: #f2f7f4;
            color: #263b32;
        }

        header {
            background: #176b4d;
            color: white;
            padding: 20px 7%;
            display: flex;
            justify-content: space-between;
            align-items: center;
            flex-wrap: wrap;
            gap: 15px;
        }

        header h2 {
            font-size: 25px;
        }

        .nav-buttons {
            display: flex;
            align-items: center;
            justify-content: flex-end;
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
            font-size: 16px;
            font-weight: bold;
            visibility: visible;
            opacity: 1;
            transition: 0.3s;
        }

        .nav-buttons a:hover {
            background: white;
            color: #176b4d;
        }

        .nav-buttons a.logout-btn {
            display: inline-flex !important;
            background: #ffffff !important;
            color: #176b4d !important;
            border: 2px solid #ffffff !important;
            font-weight: bold !important;
            visibility: visible !important;
            opacity: 1 !important;
        }

        .nav-buttons a.logout-btn:hover {
            background: #dcefe5 !important;
            color: #125c40 !important;
        }

        .container {
            max-width: 1100px;
            margin: 45px auto;
            padding: 0 20px;
        }

        .welcome {
            background: white;
            padding: 40px;
            border-radius: 15px;
            box-shadow: 0 4px 18px rgba(0,0,0,0.06);
            border-left: 7px solid #21865e;
        }

        .welcome h1 {
            color: #176b4d;
            margin-bottom: 15px;
            font-size: 32px;
        }

        .welcome p {
            color: #64756c;
            line-height: 1.8;
            font-size: 17px;
        }

        .section-title {
            margin: 35px 0 20px;
        }

        .cards {
            display: grid;
            grid-template-columns: repeat(auto-fit, minmax(220px, 1fr));
            gap: 22px;
        }

        .card {
            background: white;
            padding: 28px;
            border-radius: 14px;
            box-shadow: 0 4px 15px rgba(0,0,0,0.05);
            transition: transform 0.3s;
        }

        .card:hover {
            transform: translateY(-5px);
        }

        .card h3 {
            color: #176b4d;
            margin-bottom: 14px;
        }

        .card p {
            color: #68776f;
            line-height: 1.7;
            margin-bottom: 22px;
        }

        .card a {
            display: inline-block;
            background: #21865e;
            color: white;
            padding: 12px 19px;
            border-radius: 7px;
            text-decoration: none;
        }

        .card a:hover {
            background: #125c40;
        }

        footer {
            text-align: center;
            padding: 25px;
            color: #718078;
            margin-top: 35px;
        }

        @media (max-width: 600px) {
            header {
                padding: 18px;
            }

            header h2 {
                font-size: 21px;
            }

            .nav-buttons {
                width: 100%;
                justify-content: flex-start;
            }

            .container {
                margin: 25px auto;
            }

            .welcome {
                padding: 25px;
            }

            .welcome h1 {
                font-size: 25px;
            }
        }
    </style>
</head>

<body>

<header>
    <h2>ElderCare Connect</h2>

    <nav class="nav-buttons">
        <a href="<%= request.getContextPath() %>/index.html">Home</a>

        <a href="<%= request.getContextPath() %>/volunteerLogout"
           class="logout-btn">Logout</a>
    </nav>
</header>

<main class="container">

    <section class="welcome">
        <h1>Welcome, <%= volunteerName %>!</h1>

        <p>
            Thank you for joining ElderCare Connect.
            Your kindness can make a meaningful difference
            in the lives of elderly people.
        </p>
    </section>

    <h2 class="section-title">Your Volunteer Activities</h2>

    <section class="cards">

        <div class="card">
            <h3>Explore Old Age Homes</h3>
            <p>
                Discover homes and learn about their activities.
            </p>
            <a href="<%= request.getContextPath() %>/homes">
                Explore Homes
            </a>
        </div>

        <div class="card">
            <h3>Book a Visit</h3>
            <p>
                Choose a home and request a volunteer visit.
            </p>
            <a href="<%= request.getContextPath() %>/visit-request.html">
                Book Now
            </a>
        </div>

        <div class="card">
            <h3>My Visit Requests</h3>
            <p>
                View the status of your submitted requests.
            </p>
            <a href="<%= request.getContextPath() %>/myRequests">
                View Requests
            </a>
        </div>

    </section>

</main>

<footer>
    © 2026 ElderCare Connect | Making a Difference Together
</footer>

</body>
</html>
