
package com.oldage.portal.controller;

import com.oldage.portal.dao.VisitRequestDAO;
import com.oldage.portal.model.VisitRequest;
import com.oldage.portal.model.Volunteer;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.util.List;

@WebServlet("/myRequests")
public class VolunteerRequestStatusServlet extends HttpServlet {

    private VisitRequestDAO requestDAO;

    @Override
    public void init() {
        requestDAO = new VisitRequestDAO();
    }

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
                         throws ServletException, IOException {

        response.setHeader("Cache-Control",
                "no-store, no-cache, must-revalidate");
        response.setHeader("Pragma", "no-cache");
        response.setDateHeader("Expires", 0);

        HttpSession session = request.getSession(false);

        if (session == null ||
            session.getAttribute("volunteer") == null) {

            response.sendRedirect("login.html");
            return;
        }

        Volunteer volunteer =
                (Volunteer) session.getAttribute("volunteer");

        List<VisitRequest> requests =
                requestDAO.getRequestsByVolunteerId(
                        volunteer.getVolunteerId());

        request.setAttribute("requests", requests);

        request.getRequestDispatcher("my-requests.jsp")
               .forward(request, response);
    }
}
