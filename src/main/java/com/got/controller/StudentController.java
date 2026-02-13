package com.got.controller;

import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
//import org.springframework.data.domain.Page;
//import org.springframework.data.domain.PageRequest;
//import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.got.dto.StudentRequestDTO;
import com.got.dto.StudentResponseDTO;
//import com.got.dto.StudentResponseDTO;
import com.got.entity.StudentEntity;
//import com.got.entity.StudentEntity;
import com.got.service.StudentService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/student")
public class StudentController {
	private final StudentService service;
	
	public StudentController(StudentService service) {
		this.service = service;
	}
	
	@PostMapping("/create")
	public String createStudent(@Valid @RequestBody StudentRequestDTO dto) {
		service.createStudent(dto);
		return "student created successfullly";
	}
	
	@GetMapping("/get")
	public Page<StudentResponseDTO> getAllStudent(@RequestParam(defaultValue = "0" ) int page, @RequestParam(defaultValue = "1") int size) {
		return service.getStudent(page, size);
	}
	
	@DeleteMapping("/delete/{rollno}")
	public ResponseEntity<String> deleteStudent(@PathVariable String rollno) {
		service.deleteStudent(rollno);
		return ResponseEntity.ok("User deleted Sucsessfully");
	}
	
	
	

}
