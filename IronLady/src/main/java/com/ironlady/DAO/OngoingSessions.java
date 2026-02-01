package com.ironlady.DAO;

public class OngoingSessions {
	private String email;
	private String mentorName;
	private String meetLink;
	private String dateTime;
	
	public OngoingSessions() {
		// TODO Auto-generated constructor stub
	}

	public OngoingSessions(String email, String mentorName, String meetLink, String dateTime) {
		this.email = email;
		this.mentorName = mentorName;
		this.meetLink = meetLink;
		this.dateTime = dateTime;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getMentorName() {
		return mentorName;
	}

	public void setMentorName(String mentorName) {
		this.mentorName = mentorName;
	}

	public String getMeetLink() {
		return meetLink;
	}

	public void setMeetLink(String meetLink) {
		this.meetLink = meetLink;
	}

	public String getDateTime() {
		return dateTime;
	}

	public void setDateTime(String dateTime) {
		this.dateTime = dateTime;
	}

	@Override
	public String toString() {
		return "OngoingSessions [email=" + email + ", mentorName=" + mentorName + ", meetLink=" + meetLink
				+ ", dateTime=" + dateTime + "]";
	}
	
	
}
