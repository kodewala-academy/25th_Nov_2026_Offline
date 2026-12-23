package com.kodewala.scanner;

import java.util.Scanner;

//import java.lang.System; // default --> java.lang will be imported
//import java.lang.String;

public class Driver {

	public static void main(String[] args) // args was responsible for cmd line args
	{

		Scanner sc = new Scanner(System.in); // Created connection with Console

		System.out.println(" Please enter your name! ");
		String name  = sc.nextLine(); // used to read the String line --> Kodewala 
		
		System.out.println(" Pls enter you age");
		int age  = sc.nextInt(); // hit enter
		
		sc.nextLine(); // consume leftover char
		
		System.out.println(" Please enter your email! ");
        String email = sc.nextLine();
        
        System.out.println(" Name : "+ name +" , email : "+email + " , age : "+age);
	}

}
