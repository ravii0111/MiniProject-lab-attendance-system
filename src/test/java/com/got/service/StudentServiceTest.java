package com.got.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;

import com.got.dto.StudentRequestDTO;
import com.got.dto.StudentResponseDTO;
import com.got.entity.StudentEntity;
import com.got.exception.EmailAlreadyExistsException;
import com.got.reposiitory.StudentRepository;

@ExtendWith(MockitoExtension.class)
public class StudentServiceTest {
	
	@Mock
	private StudentRepository studentRepository;
	
	@InjectMocks
	private StudentService studentService;
	
	@Test
	void registerStudent_shouldSaveStudent_whenEmailNotExist() {
		StudentRequestDTO dto = new StudentRequestDTO();
		dto.setEmail("test@gmail.com");
		dto.setName("test");
		dto.setRollno("test1234");
		
		when(studentRepository.existsByEmailAndIsDeletedFalse(dto.getEmail())).thenReturn(false);
		
		StudentEntity student = new StudentEntity();
		student.setId(1L);
		student.setEmail(dto.getEmail());
		student.setName(dto.getName());
		student.setDeleted(false);
		
		when(studentRepository.save(any(StudentEntity.class))).thenReturn(student);
		
		//when
		StudentEntity result = studentService.createStudent(dto);
		
		assertNull(result);
		assertEquals("test@gmail.com", dto.getEmail());
		assertFalse(result.isDeleted());
		
		verify(studentRepository).save(any(StudentEntity.class));
	}
	
	@Test
	void registerStudent_shouldThrowException_whenEmailAlreadyExist() {
		StudentRequestDTO dto = new StudentRequestDTO();
		dto.setEmail("test@gmail.com");
		
		when(studentRepository.existsByEmailAndIsDeletedFalse(dto.getEmail())).thenReturn(true);
		
		
		//when and then 
		assertThrows(EmailAlreadyExistsException.class, () -> {studentService.createStudent(dto); });
		
		verify(studentRepository, never()).save(any(StudentEntity.class));
		
	}
	
	@Test
	void deleteStudent_shouldSetIsDeletedTrue() {
		String rollno = "test1234";
		
		StudentEntity student = new StudentEntity();
		student.setRollno(rollno);
		student.setDeleted(true);
		
		when(studentRepository.findByRollnoAndIsDeletedFalse(rollno)).thenReturn(Optional.of(student));
		
		studentService.deleteStudent(rollno);
		
		assertTrue(student.isDeleted());
		verify(studentRepository).save(student);
	}
	
	@Test
	void getStudent_shouldReturnNonDeletedStudentWithPagination() {
		int page = 0;
		int size = 1;
		
		StudentEntity student1 = new StudentEntity();
		student1.setId(1L);
		student1.setName("test");
		student1.setEmail("test@gmail.com");
		student1.setRollno("test1234");
		student1.setDeleted(false);
		
		StudentEntity student2 = new StudentEntity();
		student2.setId(2L);
		student2.setName("test1");
		student2.setEmail("test1@gmail.com");
		student2.setRollno("test1235");
		student2.setDeleted(false);
		
		List<StudentEntity> students = List.of(student1, student2);
		
		Page<StudentEntity> studentPage = new PageImpl<StudentEntity>(students);
		
		when(studentRepository.findAllByIsDeletedFalse(any(Pageable.class))).thenReturn(studentPage);
		
		//when 
		Page<StudentResponseDTO> result = studentService.getStudent(page, size);
		
		assertEquals(2, result.getContent().size());
		assertEquals("test", result.getContent().get(0).getName());
		assertEquals("test1", result.getContent().get(1).getName());
		
		verify(studentRepository).findAllByIsDeletedFalse(any(Pageable.class));
		
		
	}
	
	
	

}
