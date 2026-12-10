package com.kodewala.exceptionhandling.day45;

public class Test {

	public static void main(String[] args) {
		BankingWithdrawlSystem bws = new BankingWithdrawlSystem(null, 23482320, 40000, 0);
		bws.doWithdraw(40000, 0 ,null);
        bws.displayBankingWithdrawlSystem();
	}

}
