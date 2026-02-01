package com.ironlady.servlets;

import java.io.IOException;
import java.io.PrintWriter;

import com.ironlady.DAO.Leads;
import com.ironlady.Leads_DAO_Imple.LeadsDAOImple;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/connect")
public class ConnectServlet extends HttpServlet {

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String fullName = request.getParameter("fullName");
		String phone = request.getParameter("countryCode") + " " + request.getParameter("phone");
		String email = request.getParameter("email");
		String program = request.getParameter("program");
		String message = request.getParameter("message");

		LeadsDAOImple ldi = new LeadsDAOImple();

		Leads lead = ldi.getLeads(email);

		if (lead == null) {

			lead = new Leads(fullName, phone, email, program, message);

			int res = ldi.addLead(lead);

			if (res > 0) {
				request.setAttribute("msg", "Lead created successfully!");
			} else {
				request.setAttribute("msg", "Failed to create lead. Try again.");
			}

			request.getRequestDispatcher("index.jsp").forward(request, response);
		} else {
			request.setAttribute("msg", "You Need to Complete the Previous Session!!!");
			request.getRequestDispatcher("index.jsp").forward(request, response);
		}

	}

}
