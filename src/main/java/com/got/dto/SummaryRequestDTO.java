package com.got.dto;

import java.time.LocalDate;

import jakarta.validation.constraints.NotNull;

public class SummaryRequestDTO {
	@NotNull
	private LocalDate date;
	
	public SummaryRequestDTO() {
		// TODO Auto-generated constructor stub
	}

	public LocalDate getDate() {
		return date;
	}

	public void setDate(LocalDate date) {
		this.date = date;
	}
	
	

}
