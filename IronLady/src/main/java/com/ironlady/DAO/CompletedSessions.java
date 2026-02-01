package com.ironlady.DAO;

public class CompletedSessions {
//	email, mentor_name, date_and_time, date_and_time, phone, program, status
	
	private String email;
	private String mentor_name;
	private String date_and_time;
	private String name;
	private String phone;
	private String program;
	private String status;
	
	public CompletedSessions() {
		// TODO Auto-generated constructor stub
	}


	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getMentor_name() {
		return mentor_name;
	}

	public void setMentor_name(String mentor_name) {
		this.mentor_name = mentor_name;
	}

	public String getDate_and_time() {
		return date_and_time;
	}

	public void setDate_and_time(String date_and_time) {
		this.date_and_time = date_and_time;
	}

	public String getPhone() {
		return phone;
	}

	public void setPhone(String phone) {
		this.phone = phone;
	}

	public String getProgram() {
		return program;
	}

	public void setProgram(String program) {
		this.program = program;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}
	

	public String getName() {
		return name;
	}


	public void setName(String name) {
		this.name = name;
	}


	public CompletedSessions(String email, String mentor_name, String date_and_time,String name, String phone, String program,
			String status) {
		super();
		this.email = email;
		this.mentor_name = mentor_name;
		this.date_and_time = date_and_time;
		this.phone = phone;
		this.program = program;
		this.status = status;
		this.name = name;
	}
	
}
