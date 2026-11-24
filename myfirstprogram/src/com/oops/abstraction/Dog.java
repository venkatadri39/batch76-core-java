package com.oops.abstraction;

public class Dog implements Animal {
	@Override
	 public void sound() {
		 System.out.println("dog can sounds bow bow");
		
	}
	@Override
	public void eat() {
		System.out.println("dog can eat non-veg");
	}
	@Override
	public void walk() {
		System.out.println("dog can walking");
	}
	


}