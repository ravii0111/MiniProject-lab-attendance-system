package com.got.reposiitory;

import java.util.Optional;

//import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

//import com.got.dto.StudentResponseDTO;
import com.got.entity.StudentEntity;

@Repository
public interface StudentRepository extends JpaRepository<StudentEntity, Long> {
	Page<StudentEntity> findAllByIsDeletedFalse(Pageable pageable); 
	boolean existsByEmailAndIsDeletedFalse(String email);
	boolean existsByRollnoAndIsDeletedFalse(String rollno);
	Optional<StudentEntity>  findByRollnoAndIsDeletedFalse(String rollno);
	void deleteByRollnoAndIsDeletedFalse(String rollno);
	

}
