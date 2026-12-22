package com.kodewala.cf2;

public class Discount {
	
	public int applyDiscount(int amount) {
		int finalPrice=0;

		if (amount > 0 && amount <= 5000) 
		{
			finalPrice = amount;
		}
		else if (amount > 5000 && amount <= 10000) 
		{
			finalPrice = amount - (amount * 5 / 100);
			
		} 
		else if (amount > 10000 && amount <= 100000) 
		{
			finalPrice = amount - (amount * 10 / 100);
			
		} 
		else 
		{
			finalPrice = amount - (amount * 50 / 100);
		}

		return finalPrice;
	}

}
