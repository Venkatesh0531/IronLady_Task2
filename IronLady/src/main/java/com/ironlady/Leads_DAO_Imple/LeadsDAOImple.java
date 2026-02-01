package com.ironlady.Leads_DAO_Imple;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

import com.ironlady.DAO.Leads;
import com.ironlady.utility.DB_Connection;

public class LeadsDAOImple {

	private static Connection connection = DB_Connection.getConnection();

	public static Leads getLeads(String email) {

		Leads lead = null;

		String GET_LEAD_DETAILS_BY_EMAIL = "select * from new_connection_db where email = ?";

		try {
			PreparedStatement pstmt = connection.prepareStatement(GET_LEAD_DETAILS_BY_EMAIL);

			pstmt.setString(1, email);

			ResultSet res = pstmt.executeQuery();

			while (res.next()) {

				String fullname = res.getString(1);
				String phone = res.getString(2);
				String email1 = res.getString(3);
				String program = res.getString(4);
				String message = res.getString(5);
				String status = res.getString(6);

				lead = new Leads(fullname, phone, email1, program, message, status);

			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return lead;

	}
	
	
	public int addLead(Leads lead) {
		
		String INSERT_LEAD = "INSERT INTO new_connection_db (fullname, phone, email, program, message) VALUES (?,?,?,?,?)";
		
		int res = 0;
		try {
			
			PreparedStatement pstmt = connection.prepareStatement(INSERT_LEAD);
			
			pstmt.setString(1, lead.getFullName());
			pstmt.setString(2, lead.getPhone());
			pstmt.setString(3, lead.getEmail());
			pstmt.setString(4, lead.getProgram());
			pstmt.setString(5, lead.getMessage());

			
			res = pstmt.executeUpdate();
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return res;
	}
	
	
	public static ArrayList<Leads> getAllLeadsDetails() {
		
		ArrayList<Leads> leads = new ArrayList<Leads>();
	
		String GET_ALL_LEADS_DETAILS = "select * from new_connection_db";
		
		try {
			Statement statement = connection.createStatement();
			
			ResultSet res = statement.executeQuery(GET_ALL_LEADS_DETAILS);
			
//		fullname, phone, email, program, message
			while(res.next()) {
				String fullname = res.getString(1);
				String phone = res.getString(2);
				String email = res.getString(3);
				String program = res.getString(4);
				String message = res.getString(5);
				String status = res.getString(6);

				Leads lead = new Leads(fullname, phone, email, program, message, status);
				
				leads.add(lead);
			}	
		} 
		catch (SQLException e) {
			e.printStackTrace();
		}
		return leads;	
	}


	public int deleteLead(String email) {
		String DELETE_LEAD = "DELETE FROM new_connection_db WHERE email = ?";

	    int res = 0;

	    try (Connection con = DB_Connection.getConnection();
	         PreparedStatement pstmt = con.prepareStatement(DELETE_LEAD)) {

	        pstmt.setString(1, email);
	        res = pstmt.executeUpdate();

	    } catch (SQLException e) {
	        e.printStackTrace();
	    }

	    return res;
	}
	
	
	public int updateSessionStatus(String email) {

	    String SQL = "UPDATE new_connection_db SET status='Session Scheduled' WHERE email=?";

	    try (Connection con = DB_Connection.getConnection();
	         PreparedStatement ps = con.prepareStatement(SQL)) {

	        ps.setString(1, email);
	        return ps.executeUpdate();

	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	    return 0;
	}

}
