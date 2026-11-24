package strings;

import java.util.Scanner;

public class ReverseString {
	
	

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("enter the  string :");
		String s =sc.next();
		String rev ="";
		
		for(int i=0;i<s.length();i++) {
			rev=s.charAt(i)+rev;
		}
		System.out.println(rev);
		

	
	if(s.equalsIgnoreCase(rev)) {
		System.out.println("the given string is palindrome");
	}
	else {
		System.out.println("the given string is not palindrome");
		
	}
	sc.close();
	}
}


