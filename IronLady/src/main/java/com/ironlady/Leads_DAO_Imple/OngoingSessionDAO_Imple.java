package com.ironlady.Leads_DAO_Imple;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.ironlady.DAO.Leads;
import com.ironlady.DAO.OngoingSessions;
import com.ironlady.utility.DB_Connection;

public class OngoingSessionDAO_Imple {
	
	private static Connection connection = DB_Connection.getConnection();

	public int addOngoingSession(OngoingSessions os) {
		
		String INSERT_SESSION = "INSERT INTO ongoing_sessions (email, mentor_name, meetLink, datetime) VALUES (?,?,?,?)";

		int res = 0;
		try {

			PreparedStatement pstmt = connection.prepareStatement(INSERT_SESSION);

			pstmt.setString(1, os.getEmail());
			pstmt.setString(2, os.getMentorName());
			pstmt.setString(3, os.getMeetLink());
			pstmt.setString(4, os.getDateTime());

			res = pstmt.executeUpdate();

		} catch (SQLException e) {
			e.printStackTrace();
		}
		return res;
	}
	
	public OngoingSessions getSessionByEmail(String email) {
		
		OngoingSessions os = null;

		String GET_SESSION_DETAILS_BY_EMAIL = "select * from ongoing_sessions where email = ?";

		try {
			PreparedStatement pstmt = connection.prepareStatement(GET_SESSION_DETAILS_BY_EMAIL);

			pstmt.setString(1, email);

			ResultSet res = pstmt.executeQuery();

			while (res.next()) {
//		email, mentor_name, meetLink, datetime

//				String email = res.getString(1);
				String mentor_name = res.getString(2);
				String meetLink = res.getString(3);
				String datetime = res.getString(4);


				os = new OngoingSessions(email, mentor_name, meetLink, datetime);

			}

		} catch (SQLException e) {
			e.printStackTrace();
		}
		return os;
		
	}
	
	
	public int deleteSession(String email) {
		
		int res = 0;
		
		String DELETE_SESSSION = "DELETE FROM ongoing_sessions WHERE email = ?";

	    try (Connection con = DB_Connection.getConnection();
	         PreparedStatement pstmt = con.prepareStatement(DELETE_SESSSION)) {

	        pstmt.setString(1, email);
	        res = pstmt.executeUpdate();

	    } catch (SQLException e) {
	        e.printStackTrace();
	    }

	    return res;
		
	}
}
