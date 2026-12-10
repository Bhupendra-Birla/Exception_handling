package com.kodewala.exceptionhandling.day44;

public class StudentResultCalculater {

	public static void main(String[] args) {
		try {
		String name = args[0]; // if an exception occur on this line then are all the lines below is ignored.
		int subjects = Integer.parseInt(args[1]);
		int marks = Integer.parseInt(args[2]);
		
		StudentResultCalculater.calculateResult(name, subjects, marks);
		}
		catch(ArrayIndexOutOfBoundsException e) {
			
			System.out.println("handle array Index Out Of Bound Exception");
			//It provides the information about the exception in which line Exception come.
			e.printStackTrace();
		}
		
		catch(NumberFormatException e) {
			System.out.println("Handle NFE");
			e.printStackTrace();
		}
	}
	
	public static void calculateResult(String name , int subjects ,int marks){
		
		int totalMarks = marks*subjects;
		
		System.out.println(totalMarks);
	}

}
