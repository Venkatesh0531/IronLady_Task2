package com.ironlady.DAO;

public class Leads {
	
	
	
	private String fullName;
	private String phone;
	private String email;
	private String program;
	private String message;
	private String status;
	
	public Leads() {
		// TODO Auto-generated constructor stub
	}

	public Leads(String fullName, String phone, String email, String program, String message, String status) {
		super();
		this.fullName = fullName;
		this.phone = phone;
		this.email = email;
		this.program = program;
		this.message = message;
		this.status = status;
	}
	
	public Leads(String fullName, String phone, String email, String program, String message) {
		super();
		this.fullName = fullName;
		this.phone = phone;
		this.email = email;
		this.program = program;
		this.message = message;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getFullName() {
		return fullName;
	}

	public void setFullName(String fullName) {
		this.fullName = fullName;
	}

	public String getPhone() {
		return phone;
	}

	public void setPhone(String phone) {
		this.phone = phone;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getProgram() {
		return program;
	}

	public void setProgram(String program) {
		this.program = program;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	@Override
	public String toString() {
		return "Leads [fullName=" + fullName + ", phone=" + phone + ", email=" + email + ", program=" + program
				+ ", message=" + message + ", status=" + status + "]";
	}


	
	
	
}
