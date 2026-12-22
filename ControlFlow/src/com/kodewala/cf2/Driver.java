package com.kodewala.cf2;

public class Driver {

	public static void main(String[] args)
	{
		int price = Integer.parseInt(args[0]);
		Discount discount = new Discount();
		int finalAmount = discount.applyDiscount(price);
		System.out.println(" Fare : " + price + " and after discount : " + finalAmount);
	}
}