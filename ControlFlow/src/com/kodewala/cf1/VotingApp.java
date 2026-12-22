package com.kodewala.cf1;

public class VotingApp 
{
	// if age is 18 or above, allowed to vote. else not allowed.
  public void doVoting(int age, String name)
  {
	  
		if (age >= 18)
		{
			System.out.println(name + " is allowed to Vote.");
		}
	  else
	  {
		  System.err.println(name +" is Not allowed to Vote");
	  }
	  
  }
}
