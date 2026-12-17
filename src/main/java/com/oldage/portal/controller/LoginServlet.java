
package com.oldage.portal.controller;

import com.oldage.portal.dao.VolunteerDAO;
import com.oldage.portal.model.Volunteer;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    private VolunteerDAO volunteerDAO;

    @Override
    public void init() {
        volunteerDAO = new VolunteerDAO();
    }

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
                          throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        String email = request.getParameter("email");
        String password = request.getParameter("password");

        if (email == null || email.isBlank()
                || password == null || password.isBlank()) {

            response.sendRedirect(
                request.getContextPath() + "/login.html?error=empty"
            );
            return;
        }

        try {
            Volunteer volunteer =
                volunteerDAO.loginVolunteer(email.trim(), password);

            if (volunteer != null) {

                HttpSession oldSession = request.getSession(false);

                if (oldSession != null) {
                    oldSession.invalidate();
                }

                HttpSession session = request.getSession(true);

                session.setAttribute("volunteer", volunteer);
                session.setMaxInactiveInterval(30 * 60);

                response.sendRedirect(
                    request.getContextPath()
                    + "/volunteer-dashboard.jsp"
                );

            } else {
                response.sendRedirect(
                    request.getContextPath() + "/login.html?error=invalid"
                );
            }

        } catch (Exception e) {

            getServletContext().log("Volunteer login error", e);

            response.sendError(
                HttpServletResponse.SC_INTERNAL_SERVER_ERROR,
                "Unable to process login."
            );
        }
    }
}
