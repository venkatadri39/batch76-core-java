package com.multithreading;

public class Therad1 {

	public static void main(String[] args) {
	System.out.println(Thread.currentThread().getName());
	Therad1 th = new Therad1();
	th.hello();
	

	}
	void hello() {
		System.out.println("hello");
	}

}

