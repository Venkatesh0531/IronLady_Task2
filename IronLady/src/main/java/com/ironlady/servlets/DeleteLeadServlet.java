package com.ironlady.servlets;

import java.io.IOException;

import com.ironlady.Leads_DAO_Imple.LeadsDAOImple;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/deleteLead")
public class DeleteLeadServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String email = request.getParameter("email");

        LeadsDAOImple ldi = new LeadsDAOImple();
        ldi.deleteLead(email);

        // reload list after delete
        response.sendRedirect("existingleads");
    }
}

