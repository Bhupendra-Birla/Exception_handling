package com.kodewala.exceptionhandling.day47_2;

public class Driver1 {

	public static void main(String[] args){
		
		System.out.println("Main method started"
				+ "");
		WithDrawal w = new WithDrawal();
	try {
		w.withdrawMoney(5000, 4000);
	}
	catch (Exception e) {
		e.printStackTrace();
	}
	  System.out.println("Main method ended");
	}

}
