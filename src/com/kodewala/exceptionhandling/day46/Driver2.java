package com.kodewala.exceptionhandling.day46;
/**
 * Compiler knowns about an compile time exception . Compile-time/unchecked exception is more
 * critical exception so it must be handle at compile time. otherwise compiler will give error. 
 */
public class Driver2 {

	public static void main(String[] args) {
		String  name = null;
//		System.out.println(name.length());
		
		String className = "com.kodewala.exceptionhandling.Driver2";
		
		try {
			Class.forName(className);
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

}
