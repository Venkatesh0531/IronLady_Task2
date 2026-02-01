package com.ironlady.servlets;

import java.io.IOException;

import com.ironlady.DAO.CompletedSessions;
import com.ironlady.DAO.Leads;
import com.ironlady.DAO.OngoingSessions;
import com.ironlady.Leads_DAO_Imple.CompletedSession_DAO_Imple;
import com.ironlady.Leads_DAO_Imple.LeadsDAOImple;
import com.ironlady.Leads_DAO_Imple.OngoingSessionDAO_Imple;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/sessionCompletedServlet")
public class CompletedSessionServlet extends HttpServlet {

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

		String email = req.getParameter("email");

		if (email == null) {
			resp.sendRedirect("existingleads");
			return;
		}

		LeadsDAOImple ldi = new LeadsDAOImple();
		OngoingSessionDAO_Imple odi = new OngoingSessionDAO_Imple();
		CompletedSession_DAO_Imple cdi = new CompletedSession_DAO_Imple();

		Leads l = ldi.getLeads(email);
		OngoingSessions os = odi.getSessionByEmail(email);

		if (l == null || os == null) {
			resp.sendRedirect("existingleads");
			return;
		}

		CompletedSessions completedSessions = new CompletedSessions(email, os.getMentorName(), os.getDateTime(),
				l.getFullName(), l.getPhone(), l.getProgram(), "COMPLETED");

		cdi.addCompletedSessions(completedSessions);

		ldi.deleteLead(email);
		odi.deleteSession(email);

		// 🔥 THIS IS THE KEY
		resp.sendRedirect(req.getContextPath() + "/existingleads");
	}
}
