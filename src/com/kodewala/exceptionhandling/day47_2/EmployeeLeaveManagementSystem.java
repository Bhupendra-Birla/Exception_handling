package com.kodewala.exceptionhandling.day47_2;

import com.kodewala.exceptionhandling.day47_3.InsufficientLeaveException;

public class EmployeeLeaveManagementSystem {

	public void processLeaveRequest(int noOfLeaves, int availableLeaves) {
		System.out.println("EmployeeLeaveManagementSystem.processLeaveRequest()  START");
		try {
			applyLeave(noOfLeaves, availableLeaves);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		System.out.println("EmployeeLeaveManagementSystem.processLeaveRequest()  END");

	}

	private void applyLeave(int noOfLeaves, int availableLeaves) throws Exception {
		System.out.println("EmployeeLeaveManagementSystem.applyLeave()  START");

		validateLeaves(noOfLeaves, availableLeaves);

		System.out.println("EmployeeLeaveManagementSystem.applyLeave()  END");
	}

	private void validateLeaves(int noOfLeaves, int availableLeaves) throws InsufficientLeaveException {
		System.out.println("EmployeeLeaveManagementSystem.validateLeaves()   START");
		if (noOfLeaves > availableLeaves) {
			throw new InsufficientLeaveException("No of leaves are Insufficient.......... Please give correct leaves");

		}
		System.out.println("EmployeeLeaveManagementSystem.validateLeaves()   END");
	}

}
