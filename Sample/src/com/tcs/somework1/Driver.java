package com.tcs.somework1;

public class Driver {

	public static void main(String[] args) {
		// array - allow us to store similar type of element as a unit.

		String cities[] = { "Bangalore", "Chennai", "Hyderabad", "Mumbai", "Bhubaneswar", "Delhi", "Kolkata", "Pune",
				"Ahmedabad" };

		System.out.println(" Total elements are : " + cities.length);

		// task is : Find the city starting with "B"
         // number of iterations are fixed --> length --> 9
		for (int index = 0; index < cities.length; index++) {
			// get an element from array.
			String currentElement = cities[index];

			if (currentElement.startsWith("X")) // true
			{
				System.out.println(currentElement);
			}
			
			System.out.println("executing...");
		}

	}

}
