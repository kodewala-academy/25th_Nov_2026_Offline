package com.kodewala.obj1;

public class SBIUser // blue print for object creation --> only one class which represent 100k + users
{
	// Attribute / data / fields / variable 
	 String firstName;
	 String lastName;
	 String userId;
	 int balance;
    public static int interestRate= 12;
    
	public SBIUser(String _firstName, String _lastName, String _userId, int _balance) // constructor --> allow us to
																						// create
																						// an object.
	{
		this.firstName = _firstName;
		this.lastName = _lastName;
		this.userId = _userId;
		this.balance = _balance;

	}
	
	
}
