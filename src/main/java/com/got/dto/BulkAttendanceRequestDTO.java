package com.got.dto;

import java.time.LocalDate;
import java.util.List;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

public class BulkAttendanceRequestDTO {
	@NotNull
	private LocalDate date;
	
	@NotEmpty
	private List<@Valid MarkAttendanceRequestDTO> bulkAttendance;
	
	public BulkAttendanceRequestDTO(LocalDate date, List<MarkAttendanceRequestDTO> bulkattendance) {
		this.date = date;
		this.bulkAttendance = bulkattendance;
		
	}
	
	public BulkAttendanceRequestDTO() {
		// TODO Auto-generated constructor stub
	}

	public LocalDate getDate() {
		return date;
	}

	public void setDate(LocalDate date) {
		this.date = date;
	}

	public List<MarkAttendanceRequestDTO> getBulkAttendance() {
		return bulkAttendance;
	}

	public void setBulkAttendance(List<MarkAttendanceRequestDTO> bulkAttendance) {
		this.bulkAttendance = bulkAttendance;
	}

}
