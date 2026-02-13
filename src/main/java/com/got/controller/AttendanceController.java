package com.got.controller;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.got.dto.BulkAttendanceRequestDTO;
import com.got.dto.FindStudentBetTwoDatesRequestDTO;
import com.got.dto.GetAttendanceRequest;
import com.got.dto.GetAttendanceResponseDTO;
import com.got.dto.MarkAttendanceRequestDTO;
import com.got.dto.SummaryRequestDTO;
import com.got.dto.SummaryResponseDTO;
import com.got.entity.AttendanceEntity;
import com.got.service.AttendanceService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/attendance")
public class AttendanceController {
	
	private static final Logger log = LoggerFactory.getLogger(AttendanceController.class);
	
	private final AttendanceService service;

	public AttendanceController(AttendanceService service) {
		this.service = service;
	}
	
	@PostMapping("/mark")
	public String markAttendance(@Valid @RequestBody MarkAttendanceRequestDTO dto) {
		
		log.info("Markattendance api calling");
		
		service.markAttendance(dto);
		
		log.info("Markattendance api called");
		return "Attendance marked successfully";
	}
	
	@GetMapping("/checkattendance")
	public List<GetAttendanceResponseDTO> getAttendance(@Valid @RequestBody GetAttendanceRequest req) {
		log.info("GetAttendance api calling");
		log.info("GetAttendance api called");
		return service.checkAttendance(req);
	}
	
	//“Mark attendance for multiple students at once.”
	@PostMapping("/bulk")
	public String postBulkAttendance(@Valid @RequestBody BulkAttendanceRequestDTO bulkattendance) {
		log.info("BulkAttendance api calling");
		service.bulkAttendance(bulkattendance);
		log.info("Bulkattendance api called");
		return "Bulk attendance added successfully";
	}
	
	//“Update attendance if a mistake was made (same day only).”
	@PutMapping("/update")
	public ResponseEntity<String> updateAttendance(@Valid @RequestBody MarkAttendanceRequestDTO dto) {
		log.info("UpdateAttendance api calling");
		service.updateAttendance(dto);
		log.info("UpdateAttendance api called");
		return ResponseEntity.ok("Updated successfully");
	}
	
	//“Show attendance for a student between two dates.”
	@GetMapping("/between")
	public List<GetAttendanceResponseDTO> findBetTwoDate(@Valid @RequestBody FindStudentBetTwoDatesRequestDTO dto) {
		log.info("Find between two date api calling");
		log.info("Find between two date api called");
		
		return service.findBetTwoDate(dto);
	}
	
	@GetMapping("/summary")
	public SummaryResponseDTO dailySummary(@Valid @RequestBody SummaryRequestDTO dto) {
		log.info("Daily summary api calling");
		log.info("Daily summary api called");
		return service.dailySummery(dto);
	}

}
