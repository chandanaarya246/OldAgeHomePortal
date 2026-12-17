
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
        response.setContentType("text/html;charset=UTF-8");

        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String phone = request.getParameter("phone");
        String password = request.getParameter("password");
        String skills = request.getParameter("skills");

        // Diagnostic: never print the actual password.
        System.out.println(
            "Registration diagnostic - password parameter received: "
            + (password != null && !password.isBlank())
        );

        // Validate required fields before calling the DAO.
        if (name == null || name.isBlank()
                || email == null || email.isBlank()
                || phone == null || phone.isBlank()
                || password == null || password.isBlank()
                || skills == null || skills.isBlank()) {

            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            response.getWriter().println(
                "<h2>Registration failed</h2>"
                + "<p>One or more required fields are missing. "
                + "Please check the registration form.</p>"
                + "<a href='register.html'>Go back</a>"
            );
            return;
        }

        try {
            Volunteer volunteer = new Volunteer(
                0, name.trim(), email.trim(), phone.trim(),
                password, skills.trim()
            );

            boolean registered =
                volunteerDAO.registerVolunteer(volunteer);

            if (registered) {
                response.getWriter().println(
                    "<h2>Registration successful!</h2>"
                    + "<p>Your volunteer account has been created.</p>"
                    + "<a href='login.html'>Login here</a>"
                );
            } else {
                response.setStatus(
                    HttpServletResponse.SC_INTERNAL_SERVER_ERROR
                );
                response.getWriter().println(
                    "<h2>Registration failed</h2>"
                    + "<p>The account could not be created. "
                    + "Please check your details or try again.</p>"
                    + "<a href='register.html'>Try again</a>"
                );
            }

        } catch (Exception e) {
            // Log the exception, never log the password.
            getServletContext().log(
                "Error while registering volunteer", e
            );

            response.setStatus(
                HttpServletResponse.SC_INTERNAL_SERVER_ERROR
            );

            response.getWriter().println(
                "<h2>Registration failed</h2>"
                + "<p>A server error occurred. Please try again later.</p>"
                + "<a href='register.html'>Go back</a>"
            );
        }
    }
}
