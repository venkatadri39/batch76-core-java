package com.oops.abstraction;

public class TestAnimal {

	public static void main(String[] args) {
		System.out.println("welcome to the Animal park");
		System.out.println("*** cat information **");
		//up casting proceses abstraction
		Animal c = new Cat();
	
	
		c.sound();
		c.eat();
		c.walk();
		c.sleep();
		System.out.println("********* dog information");
		Animal d= new Dog();
		d.sound();
		d.eat();
		d.walk();
		c.sleep();
		
		
		

	}

}
