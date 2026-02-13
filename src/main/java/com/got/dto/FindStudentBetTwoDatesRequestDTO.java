package com.got.dto;

import java.time.LocalDate;

import jakarta.validation.constraints.NotNull;

public class FindStudentBetTwoDatesRequestDTO {
	@NotNull
	private LocalDate startDate;
	@NotNull
	private LocalDate endDate;
	
	public FindStudentBetTwoDatesRequestDTO() {
		// TODO Auto-generated constructor stub
	}

	public LocalDate getStartDate() {
		return startDate;
	}

	public void setStartDate(LocalDate startDate) {
		this.startDate = startDate;
	}

	public LocalDate getEndDate() {
		return endDate;
	}

	public void setEndDate(LocalDate endDate) {
		this.endDate = endDate;
	}
	
	
	

}
