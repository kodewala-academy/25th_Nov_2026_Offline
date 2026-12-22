package com.tcs.somework2;

public class Driver {

	public static void main(String[] args) {
		int i = 0;

		while (i < 5) // execute till value of i is less than 5
		{
			System.out.println(" values of i is " + i);
			i = i + 1;
		}
		
		System.out.println("=================================");
		
		int j = 0;
		do 
		{
			System.out.println(" executing");
			j = j+1;
		}
		while(j <5); // false

	}

}
