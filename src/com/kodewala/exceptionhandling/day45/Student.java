package com.kodewala.exceptionhandling.day45;

public class Student {

	public static void main(String[] args) {
		String sName = null;
		int sAge = Integer.parseInt(args[0]);
		int sId = 1234;
		int sWPrice = 0;

		System.out.println("main Start");
		try {
//			sAge = Integer.parseInt(args[0]);
			System.out.println(sName.length());
			try {
			System.out.println(sId / sWPrice);
		}
			catch(ArithmeticException e) {
				System.out.println("any no divide by zero::");
				e.printStackTrace();
			}
		}
			catch (Exception e) {
				System.out.println("any no divide by zero::");
				e.printStackTrace();
			}
		/**
		 * Because of this case  all exception is matching with Exception class object
		 * then remaining sub type  exception classes are unreachable.
		 */
		
		
//		 catch (ArithmeticException e) {
//
//			System.out.println(" any no divide by zero");
//			e.printStackTrace();
////			e.getClass();
//		} catch (NumberFormatException e) {
//			System.out.println("unknown error.........");
//			e.printStackTrace();
//		}

		System.out.println("main end");
	}

}
