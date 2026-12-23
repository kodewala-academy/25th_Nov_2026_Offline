package com.kodewala.cf3;

public class Driver2 {

	public static void main(String[] args) {

		int arr[] = { 2, 3, 4, 56, 788, 3, 2, 5, 8, 0, 6, 4, 3, 3, 56, 8 };
		System.out.println(" total element " + arr.length);
		
		for(int index=0; index<arr.length; index++) // max 16 time will be executed.
		{
			System.out.println(arr[index]);
		}

	}

}
