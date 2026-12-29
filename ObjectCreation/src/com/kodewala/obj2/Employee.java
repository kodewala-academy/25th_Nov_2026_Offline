package com.kodewala.obj2;

public class Employee extends Object {          // if no then Object class is the parent 
	// instance Variables OR Attributes OR Fields OR Data
	String name;
	String empID;
	int salary;

	Employee(String _name, String _empID, int _salary) // as per your requirement, add params
	{
		// set the instance variables.
		this.name = _name;
		this.empID = _empID;
		this.salary = _salary;
	}
	
	Employee()
	{
		
	}

}
