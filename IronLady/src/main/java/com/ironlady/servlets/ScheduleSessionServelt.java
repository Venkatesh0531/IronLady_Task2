package com.ironlady.servlets;

import java.io.IOException;
import java.util.Properties;

import com.ironlady.DAO.Leads;
import com.ironlady.DAO.OngoingSessions;
import com.ironlady.Leads_DAO_Imple.LeadsDAOImple;
import com.ironlady.Leads_DAO_Imple.OngoingSessionDAO_Imple;

import jakarta.mail.PasswordAuthentication;

import jakarta.mail.Message;
import jakarta.mail.Transport;
import jakarta.mail.Authenticator;

import jakarta.mail.Session;
import jakarta.mail.internet.InternetAddress;
import jakarta.mail.internet.MimeMessage;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@WebServlet("/scheduleSession")
public class ScheduleSessionServelt extends HttpServlet {

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String toEmail = request.getParameter("email");
		
		
		
		LeadsDAOImple ldi = new LeadsDAOImple();
		Leads lead = ldi.getLeads(toEmail);
		
		
		if (lead == null) {
		    request.setAttribute("alertType", "error");
		    request.setAttribute("alertMsg", "Lead not found. Please schedule from leads page.");
		    request.getRequestDispatcher("createSession.jsp").forward(request, response);
		    return;
		}
		
		String mentor = request.getParameter("mentorName");
		String sessionTime = request.getParameter("sessionTime");
		String meetLink = request.getParameter("meetLink");
		String fullName = lead.getFullName();
		String program = lead.getProgram();
		String message = lead.getMessage();
		

		LocalDateTime dateTime = LocalDateTime.parse(sessionTime);

		// Format nicely
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd MMM yyyy, hh:mm a");

		String formattedSessionTime = dateTime.format(formatter);
		

		final String fromEmail = "venkatesh.boda2003@gmail.com";
		final String password = "mgdfugilzhmfotag"; // not gmail password

		Properties props = new Properties();
		props.put("mail.smtp.auth", "true");
		props.put("mail.smtp.starttls.enable", "true");
		props.put("mail.smtp.host", "smtp.gmail.com");
		props.put("mail.smtp.port", "587");

		Session session = Session.getInstance(props, new Authenticator() {
			protected PasswordAuthentication getPasswordAuthentication() {
				return new PasswordAuthentication(fromEmail, password);
			}
		});

		try {
			Message msg = new MimeMessage(session);
			msg.setFrom(new InternetAddress(fromEmail));
			msg.setRecipients(Message.RecipientType.TO, InternetAddress.parse(toEmail));
			msg.setSubject("One-on-One Session Scheduled");

			String emailBody =
			        "Hi " + fullName + ",\n\n"
			        	      + "Greetings from Iron Lady!\n\n"
			        	      + "Your one-on-one mentoring session has been successfully scheduled. "
			        	      + "Please find the session details below:\n\n"
			        	      + "👩‍🏫 Mentor Name: " + mentor + "\n"
			        	      + "📘 Program: " + program + "\n"
			        	      + "🗓 Session Date & Time: " + formattedSessionTime + "\n"
			        	      + "⏳ Duration: 1 Hour\n"
			        	      + "🔗 Google Meet Link: " + meetLink + "\n\n"
			        	      + "📝 Your Message:\n"
			        	      + message + "\n\n"
			        	      + "Please make sure you join the session on time using the above meeting link.\n\n"
			        	      + "If you have any questions or need to reschedule, feel free to reply to this email.\n\n"
			        	      + "Wishing you a great session!\n\n"
			        	      + "Warm Regards,\n"
			        	      + "Iron Lady Team\n"
			        	      + "📧 venkatesh.boda2003@gmail.com\n"
			        	      + "🌐 https://www.iamironlady.com";


			msg.setText(emailBody);

			Transport.send(msg);
			
			ldi.updateSessionStatus(toEmail);
			
			//Adding session details to ongoing sessions
			OngoingSessions os = new OngoingSessions(toEmail, mentor, meetLink, formattedSessionTime);
			OngoingSessionDAO_Imple odi = new OngoingSessionDAO_Imple();
			int res = odi.addOngoingSession(os);
			

			request.setAttribute("alertType", "success");
		    request.setAttribute("alertMsg", "Session scheduled & email sent successfully!");

		    request.getRequestDispatcher("createSession.jsp").forward(request, response);

		} catch (Exception e) {
			e.printStackTrace();

		    request.setAttribute("alertType", "error");
		    request.setAttribute("alertMsg", "Failed to send email!");

		    request.getRequestDispatcher("createSession.jsp").forward(request, response);
		}
	}
}
