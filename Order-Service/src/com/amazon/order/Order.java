package com.amazon.order;

public class Order {
	public void placeOrder(String itemName, String desc, int price, String address, int gst) {

		System.out.println(" Placing order for :");
		System.out.println(itemName);
		System.out.println(desc);

		int finalPrice = price + (price * gst / 100);

		System.out.println(finalPrice);
		System.out.println(address);

	}
}
