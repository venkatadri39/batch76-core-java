package com.Exception;

import java.util.Scanner;
// in this program are identify the arthamaticexception ,inputdismatchexception


public class Demoe1 {

	public static void main(String[] args) {
		
		System.out.println("main method started");
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number:");
		int a =sc.nextInt();
		System.out.println("Enter B  number");
		int b = sc.nextInt();
		try {
		System.out.println(a/b);
		}
		catch(Exception e) {
			System.out.println(e);
		}
		System.out.println("have a nice day");
		System.out.println("have a nice day");
		System.out.println("have a nice day");
		System.out .println("main method ended");
		
	
		
		
	sc.close();
	
		
		
	}

}
