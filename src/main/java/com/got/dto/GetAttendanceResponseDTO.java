package com.got.dto;

import java.time.LocalDate;

import com.got.enums.AttendanceStatus;

public class GetAttendanceResponseDTO {
	private String name;
	private String rollno;
	private LocalDate date;
	private AttendanceStatus status;
	
	public GetAttendanceResponseDTO(String name, String rollno, LocalDate date, AttendanceStatus status) {
		this.name = name;
		this.rollno = rollno;
		this.date = date;
		this.status = status;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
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

	public AttendanceStatus getStatus() {
		return status;
	}

	public void setStatus(AttendanceStatus status) {
		this.status = status;
	}
	
	

}

