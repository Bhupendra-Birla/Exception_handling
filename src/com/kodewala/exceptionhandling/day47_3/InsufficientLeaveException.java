package com.kodewala.exceptionhandling.day47_3;

public class InsufficientLeaveException extends Exception {

	public InsufficientLeaveException(String msg) {
		super(msg);
	}
}
