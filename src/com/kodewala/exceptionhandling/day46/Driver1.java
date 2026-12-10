package com.kodewala.exceptionhandling.day46;

public class Driver1 {

	public static void main(String[] args) {
		
		
		System.out.println(calculateDisc(100, 10));

	}
	
	public static int calculateDisc(int amount, int disc){
		try {
		amount = amount-(amount*disc/100);
		return amount;
		}
		catch(Exception e) {
			e.printStackTrace();
		}
		/**
		 * Finally block will execute compulsory.
		 * Finally block will override the try block return amount;
		 */
		finally {
			System.out.println("calculate discount closed");
			amount = 110;
			return amount;
		}
//		return  amount;
	}

}
