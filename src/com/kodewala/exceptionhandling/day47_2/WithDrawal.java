package com.kodewala.exceptionhandling.day47_2;

public class WithDrawal {

	public void withdrawMoney(double amount, double balance) throws InsufficientBalanceException {

		System.out.println("Withdrawal process started");
		validateBalance(amount, balance);
			
		System.out.println("withdrawl process succesful");
		
		System.out.println(balance-amount);
	
		System.out.println("Withdrawal process ended");
	}

	private void validateBalance(double amount , double balance) throws InsufficientBalanceException{
		System.out.println( "validateBalance started");
		
			
		if( amount > balance) {
			System.out.println("Validating account balance");
			
			throw new InsufficientBalanceException("amount is not withdraw ....Insufficient Balance"
					+ " Insufficient balance exception occurred"
					+ " ");
	}
		
	
		System.out.println( "validateBalance ended");
		}
}

