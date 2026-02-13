package com.got.exception;

public class OnlyTodaysAttendancesCanModifiedException extends RuntimeException {
	
	public OnlyTodaysAttendancesCanModifiedException(String message) {
		super(message);
	}

}
