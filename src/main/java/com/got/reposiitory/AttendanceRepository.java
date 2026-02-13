package com.got.reposiitory;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.got.dto.GetAttendanceResponseDTO;
import com.got.entity.AttendanceEntity;
import com.got.enums.AttendanceStatus;

@Repository
public interface AttendanceRepository extends JpaRepository<AttendanceEntity, Long> {
	boolean existsByRollnoAndMarkedAt(String rollno, LocalDate date);
	List<AttendanceEntity> findFirstByRollnoAndMarkedAt(String rollno, LocalDate date);
	Optional<AttendanceEntity> findByRollnoAndMarkedAt(String rollno, LocalDate date);
	boolean existsByRollno(String rollno);
	List<AttendanceEntity> findByMarkedAtBetween(LocalDate startdate, LocalDate endDate);
	boolean existsByMarkedAt(LocalDate date);
	Optional<AttendanceEntity> findByMarkedAt(LocalDate date);
	long countByMarkedAtAndStudent_IsDeletedFalse(LocalDate date);
	long countByMarkedAtAndStatusAndStudent_IsDeletedFalse(LocalDate date, AttendanceStatus status);
	

}
