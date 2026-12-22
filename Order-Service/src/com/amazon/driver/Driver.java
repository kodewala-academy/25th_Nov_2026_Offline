package com.amazon.driver;

import com.amazon.order.Order;

public class Driver {

	public static void main(String[] args) {
        System.out.println("Driver.main() START");
        
        int gst = Integer.parseInt(args[0]);
        
		Order order = new Order();
		order.placeOrder("IPhone18", "This is iphone18", 100000, "Kodewala, BTM Bangalore", gst);
		
		System.out.println("Driver.main() END");
	}

}
