package com.kodewala.exceptionhandling.day45;

public class BankingWithdrawlSystem {
	String accHName;
	int accNo;
	int accBalance;
	int amount;

	public BankingWithdrawlSystem(String accHName, int accNo, int accBalance, int amount) {
		super();
		this.accHName = accHName;
		this.accNo = accNo;
		this.accBalance = accBalance;
		this.amount = amount;
	}

	public void displayBankingWithdrawlSystem() {
		System.out.println("Start display method");
		try {
			System.out.println(accHName.length());
		} catch (NullPointerException e) {
			System.out.println(" trying to access null  field");
			e.printStackTrace();
		} 
		System.out.println("End display method");
	}

	public void doWithdraw(int accBalance, int amount ,String accHName) {
		try {
			validateBalance(accBalance, amount);
		} catch (ArithmeticException e) {
			System.out.println(" any no divide by zero");
			e.printStackTrace();
		}
		try {

		validateLengthAccHName(accHName);
	}
		catch(NullPointerException e) {
			System.out.println("trying to access null value");
			e.printStackTrace();
		}
	}

	private static void validateBalance(int accBalance, int amount) {
		System.out.println("validateBalance start");
		System.out.println(accBalance / amount);

		if (accBalance>amount) {
			System.out.println("Withdraw successful::::");
		} else {
			System.err.println("Withdraw unsuccessful :: pls try again");
		}

		System.out.println("validateBalance end");
	}

	private void validateLengthAccHName(String accHName) {
		
		System.out.println("validateLengthAccHName ... Start");
		System.out.println(accHName.length());
		System.out.println("validateLengthAccHName ... End");

	}

}
