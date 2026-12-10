package com.kodewala.exceptionhandling.day47_1;

public class Driver {

	public static void main(String[] args)  {
	System.out.println("Driver.main()  START");
	
		PaymentMgmt paymentMgmt = new PaymentMgmt();
		
			try {
				paymentMgmt.doPayment("23421414", 1200);
			} catch (FundTransferException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			
			System.out.println("Driver.main() END");

		
	}

}
