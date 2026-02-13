package com.got.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
//import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;

import com.got.dto.StudentRequestDTO;
import com.got.dto.StudentResponseDTO;
//import com.got.dto.StudentResponseDTO;
import com.got.entity.StudentEntity;
import com.got.exception.EmailAlreadyExistsException;
import com.got.reposiitory.StudentRepository;

import jakarta.transaction.Transactional;

@Service
public class StudentService {
	
	private static final Logger log = LoggerFactory.getLogger(StudentService.class);
	
	private final StudentRepository repo;
	
	public StudentService(StudentRepository repo) {
		this.repo = repo;
	}
	
	//Method for crating student 
	public StudentEntity createStudent(StudentRequestDTO dto) {
		
		log.info("Creating student");
		
		if(repo.existsByEmailAndIsDeletedFalse(dto.getEmail())){
			log.error("Student exist already");
			throw new EmailAlreadyExistsException("Student exist already");
		}
		StudentEntity student = new StudentEntity();
		student.setName(dto.getName());
		student.setEmail(dto.getEmail());
		student.setRollno(dto.getRollno());
		
		log.info("Student created successfully");
		
		return repo.save(student);
	}	
	
	//Method for getting student with pagination
	public Page<StudentResponseDTO> getStudent(int page, int size) {
		log.info("Getting student");
		Pageable pageable = PageRequest.of(page, size);
		
		 Page<StudentEntity> studentPage = repo.findAllByIsDeletedFalse(pageable);
		 
		 log.info("Student fetched");
		 
		 return studentPage.map(student -> new StudentResponseDTO(student.getId(),student.getName(), student.getEmail(), student.getRollno()));
	}
	
	//method for delete student 
	@Transactional
	public void deleteStudent(String rollno) {
		
		log.info("Deleting student");
		StudentEntity student = repo.findByRollnoAndIsDeletedFalse(rollno).orElseThrow(() -> new RuntimeException("Student not present"));
		log.info("Student deleted");
		student.setDeleted(true);  
	}
	

}
