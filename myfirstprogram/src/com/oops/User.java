package com.oops;

public class User {
	String userName;
	String password;
	
	User(String userName,String password){
		this.userName=userName;
		this.password=password;
		
	}
	void login() {
		System.out.println(userName + "logged in sucesesfully");
	}
	void displayDetails() {
		System.out.println("userName : "+ userName);
	}

}
