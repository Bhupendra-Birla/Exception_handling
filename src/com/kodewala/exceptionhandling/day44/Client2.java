package com.kodewala.exceptionhandling.day44;

public class Client2 {

	public static void main(String[] args) {
		try {
			String name = null;
			int a = 10;
			int b = 0;
//			int c = Integer.parseInt(args[0]);
//			System.out.println(a / b);
			System.out.println(name.length());
		} catch (ArithmeticException e) {
			System.out.println("handle AE ::");
			e.printStackTrace();
		}

		catch (NullPointerException e) {
             System.out.println("handle NPE");
			e.printStackTrace();
		}

		catch (NumberFormatException e) {
			System.out.println("handle NFE");
			e.printStackTrace();
		}

		catch (ArrayIndexOutOfBoundsException e) {
			System.out.println("handle AIOOBE");
			e.printStackTrace();
		}

	}

}
