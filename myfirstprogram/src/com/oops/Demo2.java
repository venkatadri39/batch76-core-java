package com.oops;

public class Demo2 {

		void main() {
			add();
			add(100);
			add(100L);
			
			// return type is not part of method overloading
			// method overloading means parametres must be different
			//1.number of parameters must be different
			//2.types of parametrs must be different
			//3.order of paramertrs must be different
		
			
		}
		void add()
		{
			System.out.println("add method with no arg called");
		}
		
		void add(int i) {
			System.out.println("add method with int arg called");
	}
		void add(long i) {
			System.out.println("add method with long arg called");
		}
		void add(float f) {
			System.out.println("add method with float arg called ");
		}

}
