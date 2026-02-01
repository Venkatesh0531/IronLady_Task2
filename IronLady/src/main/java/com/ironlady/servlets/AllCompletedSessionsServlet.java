package com.ironlady.servlets;

import java.io.IOException;
import java.util.ArrayList;

import com.ironlady.DAO.CompletedSessions;
import com.ironlady.Leads_DAO_Imple.CompletedSession_DAO_Imple;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;


@WebServlet("/allCompletedSessions")
public class AllCompletedSessionsServlet extends HttpServlet {

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		CompletedSession_DAO_Imple cdi = new CompletedSession_DAO_Imple();
		
		ArrayList<CompletedSessions> allCompletedSessions = cdi.getAllCompletedSessions();
		
		 req.setAttribute("allCompletedSessions", allCompletedSessions);
	     req.getRequestDispatcher("showCompletedSessions.jsp").forward(req, resp);
	     
	     
	}
	
}
