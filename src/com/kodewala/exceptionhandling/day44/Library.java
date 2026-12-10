package com.kodewala.exceptionhandling.day44;

public class Library {
	
	

	public static void main(String[] args) {
		System.out.println("main start");
		int noOfBooks = 10;
		int noOfStudents = 0;
		String studentNames = null;
		try {
		System.out.println(noOfBooks/noOfStudents);
	}
		catch(ArithmeticException e) {
			System.out.println("handle AE");
			//It provides path or information about exception . in which line exception occur
			e.printStackTrace();
		}
		//Duplicate catch parameter type is not allowed
//		catch(ArithmeticException e) {
//			
//		}
		
		String arr [] = {"CoreJava" ,"AdvJava" ,"SBMS" ,"Hibernate"};
		try {
		System.out.println(arr[4]);
	}
		catch(ArrayIndexOutOfBoundsException e) {
			System.out.println("handle AIOOBE");
			e.printStackTrace();
		}
		try {
		System.out.println(studentNames.length());
		}
		
		/**
		 * Parent type catch parameter should be on last
		 * else we will get CE.
		 */
//		catch(Exception e) {
//			
//		}
		catch(NullPointerException e) {
			System.out.println("Handle NPE");
			e.printStackTrace();
		}
		try {
		int noOfWifi = Integer.parseInt(args[0]);
		}
		catch(NumberFormatException e) {
			System.out.println("handle NFE");
			e.printStackTrace();// provide information about the exception.
		}
		
		System.out.println("main end");
	}

}
