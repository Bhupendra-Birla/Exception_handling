package com.kodewala.exceptionhandling.day46;

public class InvoiceService {

	String warranty= null;
	public void generateInvoice() {
		System.out.println("Generate Invoice start:::");
		try {
			connectDB();
			System.out.println(warranty.length());
		} 
		catch(Exception e) {
			System.out.println("Unknown Exception....");
			e.printStackTrace();
		}
		//Compulsory/mandatory executable block either(exception or no exception)
		//but in one case if jvm crashed/ will die then finally block will not get executed.
		finally {
			System.out.println("close database connection");
		}
		
		System.out.println("Generate Invoice end:::");
	}
	
	
	private void connectDB() {
		System.out.println("connecting with db");
	}
}
