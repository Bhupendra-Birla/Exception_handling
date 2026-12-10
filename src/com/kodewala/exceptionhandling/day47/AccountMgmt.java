package com.kodewala.exceptionhandling.day47;

public class AccountMgmt {

	
	public void openAccount(String name,String accNum) {
		
		System.out.println("AccountMgmt.openAccount()  START");
		
		activateAccount(accNum);
		System.out.println("AccountMgmt.openAccount()    END");
		
	}
	
	private void activateAccount(String accNum){
		System.out.println("AccountMgmt.activateAccount()  START");
		try {
		checkAccStatus(null);
		}
		catch(Exception e) {
			e.printStackTrace();
		}
		System.out.println("AccountMgmt.activateAccount()  END");
		
	}
	
	private boolean checkAccStatus(String accNum) throws ClassNotFoundException,Exception{
		System.out.println("AccountMgmt.checkAccStatus()  START");
		try {
		accNum.startsWith("SBI");
		}
		catch(Exception e) {
			//either exception handled or thrown it to caller.
			// we give only meaningful message to the caller method .
			//Not all the information give to caller.
			throw new Exception("Acc Num is not starting with SBI");
		}
		System.out.println("AccountMgmt.checkAccStatus()   END");
		return false;
		
	}
}
