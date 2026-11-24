package com.oops.abstraction;

public class Cat implements Animal {
	@Override

	  public void sound() {
		System.out.println("cat can sounds like Meow Meow");
	

}

	  @Override
	  public void eat() {
	System.out.println(" cat  can eat rats");
		
	  }

	  @Override
	  public void walk() {
		System.out.println("cat can walk like cat_walk");
		
	  }
}