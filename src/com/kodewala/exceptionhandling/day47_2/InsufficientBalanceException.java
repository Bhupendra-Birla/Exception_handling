package com.kodewala.exceptionhandling.day47_2;

public class InsufficientBalanceException extends Exception {

	public InsufficientBalanceException(String msg) {
		super(msg);
	}
}
