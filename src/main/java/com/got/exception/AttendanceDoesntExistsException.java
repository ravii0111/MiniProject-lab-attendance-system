package com.got.exception;

public class AttendanceDoesntExistsException extends RuntimeException {
	
	public AttendanceDoesntExistsException(String message) {
		super(message);
	}

}
