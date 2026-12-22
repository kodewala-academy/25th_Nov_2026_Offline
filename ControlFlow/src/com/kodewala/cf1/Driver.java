package com.kodewala.cf1;

public class Driver {

	public static void main(String[] args) 
	{
		String name = args[0];
		int age = Integer.parseInt(args[1]);
		
		VotingApp app = new VotingApp();
		app.doVoting(age, name);

	}

}
