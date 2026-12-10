package com.kodewala.exceptionhandling.day44;

public class Driver1 {

	public static void main(String[] args) {
		Driver1 driver1 = new Driver1();
		driver1.doSomething();

	}
	
	public void doSomething() {
		System.out.println("Driver1.doSomething(Start)");
		int amount =100; 
		int parts = 0;
		String name = null;
		
		try {
			//we keep risky code inside the try block .
			System.out.println(amount/parts); // if first line gives the execption then remain will ignore
			
			System.out.println(name.length());
			
			
		}
		catch(ArithmeticException e) //this can catch on exception object nad its child objects 
		{
			
			System.out.println(" we Handle Arithmetic Exception ");
			
			//It gives the path or provides information about exception in which line no  where the exception Occurred.
			e.printStackTrace();
		}
		catch(NullPointerException e) {
			System.out.println("we handle null pointer exception");
			e.printStackTrace();
	}
		System.out.println("Driver1.doSomething(End)");
		}
		
		
		
		
	
}
