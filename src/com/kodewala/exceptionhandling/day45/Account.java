package com.kodewala.exceptionhandling.day45;

public class Account {
//	String accNo = "SBI_12313";

	public int balance = 50000;
	public int intrest = 0;
	String address[] = { "banglore", "pune", "hyderabad" };

	public void doActivateAcc(String accNo) {
		System.out.println("Account.doActivateAcc() START");
		int isAccountType = 1;
		String bankName = "state bank of india";

		validateAccDetails(accNo);

		System.out.println("Account.doActivateAcc() END");
	}

	private void validateAccDetails(String accNo) {
		System.out.println("Account.validateAccDetails() START");
		try {
            System.out.println(address[4]);
			System.out.println(balance / intrest);
		}

		catch (ArithmeticException e) {
			System.out.println("any no divide by zero");
			e.printStackTrace();
		}
		
		 catch (Exception e) {
				System.out.println("Unknown error...");
				e.printStackTrace();
			} 
		try {
			boolean isValid = accNo.startsWith("SBI");
		} catch (NullPointerException e) {
			System.out.println("if we trying to access null object or filed");
			e.printStackTrace();
		}

		System.out.println("Account.validateAccDetails() END");

	}
}
