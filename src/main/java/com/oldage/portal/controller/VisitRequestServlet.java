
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
import java.sql.Date;
import java.sql.Time;

@WebServlet("/submitRequest")
public class VisitRequestServlet extends HttpServlet {

    private VisitRequestDAO requestDAO;

    @Override
    public void init() {
        requestDAO = new VisitRequestDAO();
    }

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
                          throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        HttpSession session = request.getSession(false);

        if (session == null ||
            session.getAttribute("volunteer") == null) {

            response.sendRedirect("login.html");
            return;
        }

        try {
            Volunteer volunteer =
                (Volunteer) session.getAttribute("volunteer");

            int volunteerId = volunteer.getVolunteerId();

            int homeId = Integer.parseInt(
                request.getParameter("homeId")
            );

            Date visitDate = Date.valueOf(
                request.getParameter("visitDate")
            );

            Time visitTime = Time.valueOf(
                request.getParameter("visitTime") + ":00"
            );

            String activity = request.getParameter("activity");

            VisitRequest visitRequest = new VisitRequest(
                0, volunteerId, homeId,
                visitDate, visitTime, activity, "Pending"
            );

            boolean submitted =
                requestDAO.submitRequest(visitRequest);

            response.setContentType("text/html;charset=UTF-8");

            if (submitted) {
                response.getWriter().println(
                    "<h2>Visit request submitted successfully!</h2>"
                );
            } else {
                response.getWriter().println(
                    "<h2>Request submission failed.</h2>"
                );
            }

        } catch (Exception e) {
            response.setStatus(
                HttpServletResponse.SC_BAD_REQUEST
            );
            response.getWriter().println(
                "<h2>Invalid request details.</h2>"
            );
        }
    }
}

