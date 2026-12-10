package com.kodewala.exceptionhandling.day44;

public class OnlineShoppingCart {

	public static void main(String[] args) {
		System.out.println("main start"); 
      try {
		int productId = Integer.parseInt(args[0]);
         
      }
      catch(NumberFormatException e) {
    	  System.out.println("handle NFE");
    	  //It provides info about the exception or path of exception
    	  e.printStackTrace();
      }
      OnlineShoppingCart.doShopping();
      System.out.println("main end"); 
	}

	public static void doShopping() {
		System.out.println("OnlineShoppingCart.doShopping(start)");
		int price = 50000;
		int products = 0;
		String productName = null;
		
		String product [] = {"Laptop" ,"Computer" ,"Mobile"};
		try {
            System.out.println(product[3]);
		}
		catch(ArrayIndexOutOfBoundsException e) {
			System.out.println("handle  AIOOBE");
			e.printStackTrace();
		}
		try {
			System.out.println(price / products);
		} catch (ArithmeticException e) {
			System.out.println("Handle AE");
			e.printStackTrace();
		}
		try {
			System.out.println(productName.length());
		} catch (NullPointerException e) {

			System.out.println("Handle NPE");
			e.printStackTrace();
		}

		System.out.println("OnlineShoppingCart.doShopping(end)");
	}
}
