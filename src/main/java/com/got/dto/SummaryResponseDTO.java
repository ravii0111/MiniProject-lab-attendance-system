package com.got.dto;

import java.time.LocalDate;

public class SummaryResponseDTO {
	private LocalDate date;
	private long totalStudent;
	private long presentStudent;
	private long absentStudent;
	private double presentPercentage;
	//private String message;
	
//	public String getMessage() {
//		return message;
//	}
//
//	public void setMessage(String message) {
//		this.message = message;
//	}

	public SummaryResponseDTO() {
		// TODO Auto-generated constructor stub
	}

	public LocalDate getDate() {
		return date;
	}

	public void setDate(LocalDate date) {
		this.date = date;
	}

	public long getTotalStudent() {
		return totalStudent;
	}

	public void setTotalStudent(long totalStudent) {
		this.totalStudent = totalStudent;
	}

	public long getPresentStudent() {
		return presentStudent;
	}

	public void setPresentStudent(long presentStudent) {
		this.presentStudent = presentStudent;
	}

	public long getAbsentStudent() {
		return absentStudent;
	}

	public void setAbsentStudent(long absentStudent) {
		this.absentStudent = absentStudent;
	}

	public double getPresentPercentage() {
		return presentPercentage;
	}

	public void setPresentPercentage(double presentPercentage) {
		this.presentPercentage = presentPercentage;
	}
	
	

}
