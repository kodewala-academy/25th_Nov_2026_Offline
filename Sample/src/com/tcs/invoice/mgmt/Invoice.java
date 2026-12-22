package com.tcs.invoice.mgmt;

public class Invoice {
	public int generateInvoice(int gst, int amount) 
	{
		System.out.println("Invoice.generateInvoice()......");

		int finalAmount = amount + (amount * gst) / 100;
		return finalAmount;
	}
}
