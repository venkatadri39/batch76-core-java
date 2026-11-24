package com.oops.abstraction;
//interface  cannot have constructors
// By default interface is abstract whether  we give or not
// interface tells what to do but not how to do
//by default interface methods are public & abstract

public abstract interface Animal {
	public abstract void sound();
	public abstract void eat();
	public abstract void walk();
	default void sleep() {
		System.out.println("Animals are sleeping");
		
	}
	
	
	
	
	
	
	
	
	public static void main(String[]args) {
		System.out.println("main method strated");
	
	}
	

}
