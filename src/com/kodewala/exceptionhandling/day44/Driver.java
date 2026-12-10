package com.kodewala.exceptionhandling.day44;
/**
 * Arithmetic Exception -> when we are divide any no by zero .
 * NumberFormatException -> when we try to convert invalid string into integer .
 * NullPointerException  -> when we try to access an field or object that contains null.
 * ArrayIndexOutOfBound Exception -> when we try to access an array index that does'nt exist in the array. 
 * 
 * 
 * try{Contains risky code. if first stmt give an exception then remaining all the
 * exception of try block will not be execute}
 * 
 * we can write multiple catch blocks to handle the exception.
 * 
 */

class Account{
	
}
public class Driver {

	public static void main(String[] args) {
		
//		String name = args[0];
//		int marks = Integer.parseInt(args[1]);
		
//		String name = "Bhupendra";
//		name = null;
		
		int amount = 100;
		int parts = 0;
		
		System.out.println(amount/parts);
		
//		System.out.println(name.length());
//		
//		System.out.println(name);
//		System.out.println(marks);

	}

}
