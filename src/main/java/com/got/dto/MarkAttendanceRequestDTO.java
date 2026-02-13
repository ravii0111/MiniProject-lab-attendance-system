package com.got.dto;

import com.got.enums.AttendanceStatus;

import jakarta.validation.constraints.NotBlank;

public class MarkAttendanceRequestDTO {
	@NotBlank(message = "Roll number required")
	private String rollno;
	
	private AttendanceStatus status;
	
	public MarkAttendanceRequestDTO(String rollno, AttendanceStatus status) {
		this.rollno = rollno;
		this.status = status;
	}
	
	public MarkAttendanceRequestDTO() {
		// TODO Auto-generated constructor stub
	}

	public String getRollno() {
		return rollno;
	}

	public void setRollno(String rollno) {
		this.rollno = rollno;
	}

	public AttendanceStatus getStatus() {
		return status;
	}

	public void setStatus(AttendanceStatus status) {
		this.status = status;
	}
	
	
	

	
}
