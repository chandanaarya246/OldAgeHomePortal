
package com.oldage.portal.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

@WebServlet("/adminLogin")
public class AdminLoginServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
                          throws ServletException, IOException {

        String username = request.getParameter("username");
        String password = request.getParameter("password");

        String adminUsername = System.getenv("ADMIN_USERNAME");
        String adminPassword = System.getenv("ADMIN_PASSWORD");

        if (adminUsername != null &&
            adminPassword != null &&
            adminUsername.equals(username) &&
            adminPassword.equals(password)) {

            HttpSession session = request.getSession();
            session.setAttribute("admin", true);

            response.sendRedirect("adminRequests");

        } else {
            response.sendRedirect("admin-login.html?error=1");
        }
    }
}
