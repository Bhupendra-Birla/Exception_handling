package com.kodewala.exceptionhandling.day44;

public class Client {

	public static void main(String[] args) {

		Client.doSomething();

//		System.out.println(firstName);

	}

	public static void doSomething() {
		String firstName = null;
		int firstNo = 50;
		int secondNo = 0;
		System.out.println("Client.doSomething(Start)");
		try {
			System.out.println(firstNo / secondNo); // if exception come then ignore all the below lines inside try
													// block
			System.out.println(firstName.length());
		} catch (NullPointerException e) {
			System.out.println("Handle NPE");

			e.printStackTrace();

		}

		catch (ArithmeticException e) {
			System.out.println("Handle AE");
			e.printStackTrace();
		}
		System.out.println("Client.doSomething(End)");
	}

}
