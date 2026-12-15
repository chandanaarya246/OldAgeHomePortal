
package com.oldage.portal.controller;

import com.oldage.portal.dao.VisitRequestDAO;
import com.oldage.portal.model.VisitRequest;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.util.List;

@WebServlet("/adminRequests")
public class AdminRequestServlet extends HttpServlet {

    private VisitRequestDAO requestDAO;

    @Override
    public void init() {
        requestDAO = new VisitRequestDAO();
    }

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
                         throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null ||
            session.getAttribute("admin") == null ||
            !Boolean.TRUE.equals(session.getAttribute("admin"))) {

            response.sendRedirect("admin-login.html");
            return;
        }

        List<VisitRequest> requests =
                requestDAO.getAllRequests();

        request.setAttribute("requests", requests);

        request.getRequestDispatcher("admin-requests.jsp")
               .forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
                          throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null ||
            !Boolean.TRUE.equals(session.getAttribute("admin"))) {

            response.sendRedirect("admin-login.html");
            return;
        }

        try {
            int requestId = Integer.parseInt(
                    request.getParameter("requestId"));

            String status = request.getParameter("status");

            if (!"Approved".equals(status) &&
                !"Rejected".equals(status)) {

                response.sendError(
                    HttpServletResponse.SC_BAD_REQUEST);
                return;
            }

            requestDAO.updateStatus(requestId, status);

            response.sendRedirect("adminRequests");

        } catch (NumberFormatException e) {
            response.sendError(
                HttpServletResponse.SC_BAD_REQUEST);
        }
    }
}
