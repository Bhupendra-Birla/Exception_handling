package com.kodewala.exceptionhandling.day47_1;

public class PaymentMgmt {

	public void doPayment(String accNo, int amount) throws FundTransferException {

		try {
			checkBalance(accNo, amount);
		} catch (InsufficientBalanceException e) {

			throw new FundTransferException("You do not have enough balance" + " recently account is open so "
					+ " pls wait 24 hours for trasferring money..");
		}

	}

	private boolean checkBalance(String accNo, int amount) throws InsufficientBalanceException {
		int balance = 1000;

		if (amount > balance) {
			throw new InsufficientBalanceException(accNo);
		} else {
			System.out.println("We can easily check the exception");
		}
		return false;
	}
}
