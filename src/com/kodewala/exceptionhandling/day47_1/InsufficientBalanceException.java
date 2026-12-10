package com.kodewala.exceptionhandling.day47_1;
/**
 * Custom Exception -->
 * 1. we can create custom exception by using create a class extends
 * through RuntimeException or Exception .
 * 2. create a  constructor  and give the message.
 *  
 * 
 */
public class InsufficientBalanceException extends Exception {

	public InsufficientBalanceException(String msg) {
		
		super(msg);
	}
}
