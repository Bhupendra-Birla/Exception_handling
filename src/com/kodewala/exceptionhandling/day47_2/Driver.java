package com.kodewala.exceptionhandling.day47_2;
/**
 * throws  --> is used in method signature to may come the exception in the method.
 * throw --> is used to create new exception object / throwing a  new exception.
 * 
 */
public class Driver {

	
	public void doPayment(int amount ,int discount){
		System.out.println("Driver.doPayment()  START ");
		try {
			applyDiscount(amount, discount);
		} catch (Exception e) {
			
			e.printStackTrace();
		}
		
		System.out.println("Driver.doPayment()  END  ");
	}
	
	          
	private void applyDiscount(int amount, int discount) throws Exception {
		System.out.println("Driver.applyDiscount()  START");
		if(amount>0) {
			try {
			amount = amount/discount;
			}
			
			catch(ArithmeticException e) {
				throw new Exception("Discount is not applied");
			}
		}
		System.out.println("Driver.applyDiscount()  END ");
	}
	
	
	
	
	
	
	
	
	public static void main(String[] args) {
		
		Driver d = new Driver();
		d.doPayment(5000, 0);
		
		

	}

}
