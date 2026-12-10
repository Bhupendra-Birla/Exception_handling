package com.kodewala.exceptionhandling.day45;

public class Employee {

	String empName ;
	String empAddress[] = {"hyd","bangalore","pune","mumbai"};
	int empSalary ;
	int empAccBalance;
	int bonus ;
	int gst ;
	
	
	public Employee(String empName, int empSalary, int empAccBalance, int bonus, int gst) {
		super();
		this.empName = empName;
		this.empSalary = empSalary;
		this.empAccBalance = empAccBalance;
		this.bonus = bonus;
		this.gst = gst;
	}


	public void  sendEmpSalary(String empName ,int empSalary,int empAccBalance ,int bonus,int gst ) {
	 System.out.println("Employee.sendEmpSalary()..Start");
	 try {
		checkEmployeeAccDetails(empName, empAccBalance, gst);
	 }
	 catch(Exception e) {
		System.out.println("if we are trying to access an value which contains null");
		e.printStackTrace();
	 }
	 
	 System.out.println("Employee.sendEmpSalary()..End");
	}
	
	
	private void checkEmployeeAccDetails(String empName,int empAccBalance , int gst ) {
		System.out.println("Employee.checkEmployeeAccDetails() START");
		try {
//			System.out.println(empName.length()); //if exception occur/raised in this line then below lines are ignored.
			                                      //then 
		System.out.println(empAccBalance/gst);
		}
		catch (ArithmeticException e) {
			
			System.out.println("AE :: no / by zero");
			e.printStackTrace();
		}
		System.out.println("Employee.checkEmployeeAccDetails() END ");
	}
	
	
}
