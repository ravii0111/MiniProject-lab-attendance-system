package com.got.dto;

import java.time.LocalDate;

public class GetAttendanceRequest {
	private String rollno;
	private LocalDate date;
	
	public GetAttendanceRequest(String rollno, LocalDate date) {
		this.rollno = rollno;
		this.date = date;
	}

	public String getRollno() {
		return rollno;
	}

	public void setRollno(String rollno) {
		this.rollno = rollno;
	}

	public LocalDate getDate() {
		return date;
	}

	public void setDate(LocalDate date) {
		this.date = date;
	}
	
	
	

}
