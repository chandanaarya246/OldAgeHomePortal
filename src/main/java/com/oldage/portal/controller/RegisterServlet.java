
package com.oldage.portal.controller;

import com.oldage.portal.dao.VolunteerDAO;
import com.oldage.portal.model.Volunteer;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {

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

        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String phone = request.getParameter("phone");
        String password = request.getParameter("password");
        String skills = request.getParameter("skills");

        Volunteer volunteer = new Volunteer(
            0, name, email, phone, password, skills
        );

        boolean registered = volunteerDAO.registerVolunteer(volunteer);

        response.setContentType("text/html;charset=UTF-8");

        if (registered) {
            response.getWriter().println(
                "<h2>Registration successful!</h2>"
            );
        } else {
            response.getWriter().println(
                "<h2>Registration failed. Please try again.</h2>"
            );
        }
    }
}
