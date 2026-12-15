
package com.oldage.portal.controller;

import com.oldage.portal.dao.OldAgeHomeDAO;
import com.oldage.portal.model.OldAgeHome;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.List;

@WebServlet("/homes")
public class HomeListServlet extends HttpServlet {

    private OldAgeHomeDAO homeDAO;

    @Override
    public void init() {
        homeDAO = new OldAgeHomeDAO();
    }

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
                         throws ServletException, IOException {

        List<OldAgeHome> homes = homeDAO.getAllHomes();

        request.setAttribute("homes", homes);

        request.getRequestDispatcher("/homes.jsp")
               .forward(request, response);
    }
}
