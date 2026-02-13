package com.got.exception;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

//import com.got.service.AttendanceDoesntExistsException;


@RestControllerAdvice
public class GlobalExceptionHandler {
	@ExceptionHandler(EmailAlreadyExistsException.class)
	public ResponseEntity<?> handleEmailAlreadyExistsException(EmailAlreadyExistsException ex) {
		return ResponseEntity.status(HttpStatus.CONFLICT).body(ex.getMessage());
	}
	
	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<Map<String, String>> handleMethodArgumentNotValidException(MethodArgumentNotValidException ex) {
		
		Map< String, String> map = new HashMap<String, String>();
		ex.getBindingResult().getFieldErrors().forEach(error -> map.put(error.getField(), error.getDefaultMessage()));
		return ResponseEntity.badRequest().body(map);
	}
	
	@ExceptionHandler(AttendanceAlreadyMarkedException.class)
	public ResponseEntity<?> handleAttendanceAlreadyMarkedException(AttendanceAlreadyMarkedException ex) {
		return ResponseEntity.status(HttpStatus.CONFLICT).body(ex.getMessage());
	}
	
	@ExceptionHandler(InvalidRollNumberException.class)
	public ResponseEntity<?> handleInvalidRollNumberException(InvalidRollNumberException ex) {
		return ResponseEntity.status(HttpStatus.CONFLICT).body(ex.getMessage());
		
	}
	
	@ExceptionHandler(StudentNotAvailableException.class)
	public ResponseEntity<?> handleStudentNotAvailableException(StudentNotAvailableException ex) {
		return ResponseEntity.status(HttpStatus.CONFLICT).body(ex.getMessage());
	}
	
	@ExceptionHandler(AttendanceNotMarkedYetException.class)
	public ResponseEntity<?> handleAttendanceNotMarkedYetException(AttendanceNotMarkedYetException ex) {
		return ResponseEntity.status(HttpStatus.CONFLICT).body(ex.getMessage());
	}
	
	@ExceptionHandler(OnlyTodaysAttendancesCanModifiedException.class)
	public ResponseEntity<?> handleOnlyTodaysAttendancesCanModifiedException(OnlyTodaysAttendancesCanModifiedException ex) {
		return ResponseEntity.status(HttpStatus.CONFLICT).body(ex.getMessage());
	}
	
	@ExceptionHandler(FutureDateCannotInsertedException.class)
	public ResponseEntity<?> handleFutureDateCannotInsertedException(FutureDateCannotInsertedException ex) {
		return ResponseEntity.status(HttpStatus.CONFLICT).body(ex.getMessage());
	}
	
	@ExceptionHandler(AttendanceDoesntExistsException.class)
	public ResponseEntity<?> handleAttendanceDoesntExistsException(AttendanceDoesntExistsException ex) {
		return ResponseEntity.status(HttpStatus.CONFLICT).body(ex.getMessage());
	}
}
