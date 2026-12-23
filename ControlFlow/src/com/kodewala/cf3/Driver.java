package com.kodewala.cf3;

import java.util.Scanner;

public class Driver {

	public static void main(String[] args) 
	{
		int luckynumber = 13;
		int numberByUser = 0;
		
		Scanner sc = new Scanner(System.in);
		
		
		
		while(luckynumber !=numberByUser)
		{
			System.out.println("Please enter your luck number!!!!");
			
			numberByUser = sc.nextInt();
			if(luckynumber ==numberByUser)
			{
				System.out.println("Congratulations, you are the winner!!!");
			}
			else
			{
				System.err.println(" Better luck next time!!! OR Try again!");
			}
		}

	}
	
	
	
	

}
