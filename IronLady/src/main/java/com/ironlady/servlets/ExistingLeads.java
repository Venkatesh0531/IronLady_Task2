package com.ironlady.servlets;

import java.io.IOException;
import java.util.ArrayList;

import com.ironlady.DAO.Leads;
import com.ironlady.Leads_DAO_Imple.LeadsDAOImple;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/existingleads")
public class ExistingLeads extends HttpServlet {
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		LeadsDAOImple ldi = new LeadsDAOImple();
		ArrayList<Leads> leadsList = ldi.getAllLeadsDetails();
		
		req.setAttribute("leadsList", leadsList);
		
		req.getRequestDispatcher("viewLeads.jsp").forward(req, resp);
	}
}
