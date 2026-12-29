package com.kodewala.obj2;

public class Driver {

	public static void main(String[] args) 
	{
		
	//	Employee employee1 = new Employee();// calling no arg constructor
		
		Employee e1 = new Employee("Ajay", "MS1234", 230000); // calling constructor which expects -
		                                                      // 3 params String, String, int
		
		
		Employee e2 = new Employee("Sanjay", "MS1431", 130000);
		
		Employee e3 = new Employee("Raza", "MS4322", 430000);
	}

}
