package com.kodewala.exceptionhandling.day44;

public class EmployeeSalaryCalculator {

	public static void main(String[] args) {

		try {
			int salary = Integer.parseInt(args[0]);
			int workingDays = Integer.parseInt(args[1]); // if Exception occur in this line then

			EmployeeSalaryCalculator.doCalculateSalary(salary, workingDays);
			
           //when we are trying to convert string invalid into integer. --> NFE
		} catch (NumberFormatException e) {
			System.out.println(" Handle Number Format Exception ");
			e.printStackTrace();
		}

	}

	public static void doCalculateSalary(int salary, int workingDays) {
		System.out.println("EmployeeSalaryCalculator.doCalculateSalary(start)");
		try {

			System.out.println((salary / workingDays));
			
           //when we are trying to divide any no by zero
			
		} catch (ArithmeticException e) {
			System.out.println("handle arithemetic exeption");
			e.printStackTrace();
		}

		System.out.println("EmployeeSalaryCalculator.doCalculateSalary(end)");
	}

}
