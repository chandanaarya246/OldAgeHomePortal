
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

        Volunteer volunteer =
                volunteerDAO.loginVolunteer(email, password);

        response.setContentType("text/html;charset=UTF-8");

        if (volunteer != null) {

            HttpSession session = request.getSession();
            session.setAttribute("volunteer", volunteer);

            response.getWriter().println(
                "<h2>Login successful! Welcome, "
                + volunteer.getName() + "</h2>"
            );

        } else {

            response.getWriter().println(
                "<h2>Invalid email or password.</h2>"
            );
        }
    }
}

