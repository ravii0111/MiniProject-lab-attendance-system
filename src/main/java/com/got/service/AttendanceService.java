package com.got.service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.got.dto.BulkAttendanceRequestDTO;
import com.got.dto.FindStudentBetTwoDatesRequestDTO;
import com.got.dto.GetAttendanceRequest;
import com.got.dto.GetAttendanceResponseDTO;
import com.got.dto.MarkAttendanceRequestDTO;
import com.got.dto.SummaryRequestDTO;
import com.got.dto.SummaryResponseDTO;
import com.got.entity.AttendanceEntity;
import com.got.entity.StudentEntity;
import com.got.enums.AttendanceStatus;
//import com.got.entity.StudentEntity;
import com.got.exception.AttendanceAlreadyMarkedException;
//import com.got.exception.AttendanceDoesntExistsException;
import com.got.exception.AttendanceNotMarkedYetException;
import com.got.exception.FutureDateCannotInsertedException;
import com.got.exception.InvalidRollNumberException;
import com.got.exception.OnlyTodaysAttendancesCanModifiedException;
import com.got.exception.StudentNotAvailableException;
import com.got.reposiitory.AttendanceRepository;
import com.got.reposiitory.StudentRepository;

//import jakarta.transaction.Transactional;

@Service
public class AttendanceService {
	private static final Logger log = LoggerFactory.getLogger(AttendanceService.class);
	
	private final AttendanceRepository attendanceRepo;
	private final StudentRepository studentRepo;
	
	public AttendanceService(AttendanceRepository attendanceRepo, StudentRepository studentRepo) {
		this.attendanceRepo = attendanceRepo;
		this.studentRepo = studentRepo;
	}
	
	//method for mark attendance
	public AttendanceEntity markAttendance(MarkAttendanceRequestDTO dto) {
		log.info("Marking attendance for rollno: {}", dto.getRollno());
		
		if(!studentRepo.existsByRollnoAndIsDeletedFalse(dto.getRollno())) {
			log.error("Invalid roll number: {}",  dto.getRollno());
			throw new InvalidRollNumberException("Invalid roll number");
		}
		
		StudentEntity student = studentRepo.findByRollnoAndIsDeletedFalse(dto.getRollno()).orElseThrow(() -> new RuntimeException("student not found"));
		
		if (attendanceRepo.existsByRollnoAndMarkedAt(dto.getRollno(), LocalDate.now())) {
			log.error("Attendance already marked for: {}", dto.getRollno() );
			throw new AttendanceAlreadyMarkedException("Attendance already marked");
		}
		
		AttendanceEntity attendance = new AttendanceEntity();
		attendance.setStudent(student);
		attendance.setRollno(dto.getRollno());
		attendance.setStatus(dto.getStatus());
		attendance.setMarkedAt(LocalDate.now());
		
		log.info("Attendance marked successfully with rollno: {}", dto.getRollno());
		
		return attendanceRepo.save(attendance);		
	}
	
	//check attendance status
	public List<GetAttendanceResponseDTO> checkAttendance(GetAttendanceRequest req) {
		
		log.info("Checking attendance for: {}", req.getRollno());
		
		if(!studentRepo.existsByRollnoAndIsDeletedFalse(req.getRollno())) {
			log.error("Student not exist with roll no {}",  req.getRollno());
			throw new StudentNotAvailableException("Student not exist");
		}
		
		if(!attendanceRepo.existsByRollno(req.getRollno())) {
			log.error("Attendance not marked yet for roll no: {}",  req.getRollno());
			throw new AttendanceNotMarkedYetException("Attendance not marked yet");
		}
		
		List<AttendanceEntity> list = attendanceRepo.findFirstByRollnoAndMarkedAt(req.getRollno(), req.getDate());
		
		log.info("Attendance checked for rollno: {}",  req.getRollno());
		
		return list.stream().map(attendance -> new GetAttendanceResponseDTO(attendance.getStudent().getName(), attendance.getStudent().getRollno(), attendance.getMarkedAt(), attendance.getStatus())).toList();
	}
	
	//get Bulk attendance
	@Transactional
	public void bulkAttendance(BulkAttendanceRequestDTO bulkAttendance) {
		//LocalDate date = bulkAttendance.getDate()
		log.info("Posting bulk attendance");
		for(MarkAttendanceRequestDTO  dto : bulkAttendance.getBulkAttendance()) {
			
			StudentEntity student = studentRepo.findByRollnoAndIsDeletedFalse(dto.getRollno()).orElseThrow();
			
			if(!studentRepo.existsByRollnoAndIsDeletedFalse(dto.getRollno()) || student == null) {
				log.error("Invalid roll number {}", dto.getRollno());
				throw new InvalidRollNumberException("Invalid roll number" + dto.getRollno());
			}
			
			if(attendanceRepo.existsByRollnoAndMarkedAt(dto.getRollno(), bulkAttendance.getDate())) {
				log.error("Attendance already marked of roll no: {}",  dto.getRollno());
				throw new AttendanceAlreadyMarkedException("Attendance already marked of roll no:" + dto.getRollno());
			}
			
			AttendanceEntity attendance = new AttendanceEntity();
			attendance.setStudent(student);
			attendance.setRollno(attendance.getStudent().getRollno());
			attendance.setMarkedAt(bulkAttendance.getDate());
			attendance.setStatus(dto.getStatus());
			
			log.info("Bulk attendance posted successfully");
		
		    attendanceRepo.save(attendance);	
			
		}
	}
	
	//“Update attendance if a mistake was made (same day only).”
	@Transactional
	public void updateAttendance(MarkAttendanceRequestDTO dto) {
		log.info("Updating attendance for rollno: {}",  dto.getRollno());
		
		if(!studentRepo.existsByRollnoAndIsDeletedFalse(dto.getRollno())) {
			log.error("Student is not present with roll no: {}",  dto.getRollno());
			throw new InvalidRollNumberException("Student is not present with roll no: " + dto.getRollno());
		}
		
		if(!attendanceRepo.existsByRollnoAndMarkedAt(dto.getRollno(), LocalDate.now())) {
			log.error("Only todays attendance can modified {}",  LocalDate.now());
			throw new OnlyTodaysAttendancesCanModifiedException("Only todays attendance can modified" + LocalDate.now());
		}
		
		AttendanceEntity attendace = attendanceRepo.findByRollnoAndMarkedAt(dto.getRollno(), LocalDate.now()).orElseThrow();
		
		log.info("Attendance updated successfully for roll no: {}", dto.getRollno());
		
		attendace.setStatus(dto.getStatus());
		
	}
	
	//“Show attendance for a student between two dates.”
	@Transactional(readOnly = true)
	public List<GetAttendanceResponseDTO> findBetTwoDate(FindStudentBetTwoDatesRequestDTO dto) {
		log.info("Finding attendance between two dates: "+"from "+dto.getStartDate()+"to "+dto.getEndDate());
		
//		if(!attendanceRepo.existsByMarkedAt(dto.getStartDate())) {
//			throw new AttendanceDoesntExistsException("Invalid date please change" + " " + dto.getStartDate());
//		}
//		
//		if (!attendanceRepo.existsByMarkedAt(dto.getEndDate())) {
//			throw new AttendanceDoesntExistsException("Invalid date please change" + " " + dto.getEndDate());
//		}
//		
		if(attendanceRepo.findByMarkedAtBetween(dto.getStartDate(), dto.getEndDate()).isEmpty()) {
			log.error("No attendance found between given dates");
			throw new AttendanceNotMarkedYetException("No attendance found between given dates");
		}
		
		
		if(dto.getStartDate().isAfter(LocalDate.now()) || dto.getEndDate().isAfter(LocalDate.now())) {
			log.error("Future date cannot acceptable");
			throw new FutureDateCannotInsertedException("Future date cannot acceptable");
		}
		
		List<AttendanceEntity>  attendance = attendanceRepo.findByMarkedAtBetween(dto.getStartDate(), dto.getEndDate());
		
		log.info("Attendance found successfully");
		
		return attendance.stream().filter(attendances -> attendances.getStudent() != null)
				.filter(attendances -> !attendances.getStudent().isDeleted())
				.map(attendances -> new GetAttendanceResponseDTO(attendances.getStudent().getName(), attendances.getRollno(), attendances.getMarkedAt(), attendances.getStatus())).toList();
	}
	
	//summary report
	
	public SummaryResponseDTO dailySummery(SummaryRequestDTO  dto) {
		
		log.info("getting summary for {}", dto.getDate());
		
		if (!attendanceRepo.existsByMarkedAt(dto.getDate())) {
			log.error("Attendace is not found on: {}", dto.getDate());
			throw new AttendanceNotMarkedYetException("Attendace is not found on:" + " " + dto.getDate());
		}
		
		long totalStudent = attendanceRepo.countByMarkedAtAndStudent_IsDeletedFalse(dto.getDate());
		long presentStudent = attendanceRepo.countByMarkedAtAndStatusAndStudent_IsDeletedFalse(dto.getDate(), AttendanceStatus.PRESENT);
		long absentStudent = attendanceRepo.countByMarkedAtAndStatusAndStudent_IsDeletedFalse(dto.getDate(), AttendanceStatus.ABSENT);
		double presentPercentage =
			    (totalStudent == 0) ? 0 :
			    ((double) presentStudent / totalStudent) * 100;
		
		
		SummaryResponseDTO summary = new SummaryResponseDTO();
		summary.setDate(dto.getDate());
		summary.setTotalStudent(totalStudent);
		summary.setPresentStudent(presentStudent);
		summary.setAbsentStudent(absentStudent);
		summary.setPresentPercentage(presentPercentage);
		//summery.setMessage(message);
		
		log.info("Summary fetched successfully");
		
		return summary;
	}
	
	
	

}
