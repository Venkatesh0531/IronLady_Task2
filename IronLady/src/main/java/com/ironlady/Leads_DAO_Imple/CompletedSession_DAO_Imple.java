package com.ironlady.Leads_DAO_Imple;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

import com.ironlady.DAO.CompletedSessions;
import com.ironlady.DAO.Leads;
import com.ironlady.utility.DB_Connection;

public class CompletedSession_DAO_Imple {
	
	public int addCompletedSessions(CompletedSessions cs) {
		
		Connection connection = DB_Connection.getConnection();
		
//		email, mentor_name, date_and_time, name, phone, program, status
		String INSERT_SESSION = "INSERT INTO completed_sessions (email, mentor_name, date_and_time, name, phone, program, status) VALUES (?,?,?,?,?,?,?)";

		int res = 0;
		try {

			PreparedStatement pstmt = connection.prepareStatement(INSERT_SESSION);

			pstmt.setString(1, cs.getEmail());
			pstmt.setString(2, cs.getMentor_name());
			pstmt.setString(3, cs.getDate_and_time());
			pstmt.setString(4, cs.getName());
			pstmt.setString(5, cs.getPhone());
			pstmt.setString(6, cs.getProgram());
			pstmt.setString(7, cs.getStatus());
			

			res = pstmt.executeUpdate();

		} catch (SQLException e) {
			e.printStackTrace();
		}
		return res;
	}
	
	
	public static ArrayList<CompletedSessions> getAllCompletedSessions() {
		
		Connection connection = DB_Connection.getConnection();
		
		ArrayList<CompletedSessions> completedSessionsList = new ArrayList<CompletedSessions>();
	
		String GET_ALL_COMPLETED_SESSION_DETAILS = "select * from completed_sessions";
		
		try {
			Statement statement = connection.createStatement();
			
			ResultSet res = statement.executeQuery(GET_ALL_COMPLETED_SESSION_DETAILS);
			
			while(res.next()) {
				String email = res.getString(1);
				String mentor_name = res.getString(2);
				String date_and_time = res.getString(3);
				String name = res.getString(4);
				String phone = res.getString(5);
				String program = res.getString(6);
				String status = res.getString(7);

//				email, mentor_name, date_and_time, name, phone, program, status
				
				CompletedSessions cs = new CompletedSessions(email, mentor_name, date_and_time, name, phone, program, status);
				
				completedSessionsList.add(cs);
			}	
		} 
		catch (SQLException e) {
			e.printStackTrace();
		}
		return completedSessionsList;	
	}
	
	
}
