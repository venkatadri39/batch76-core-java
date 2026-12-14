package com.collections;

import java.util.ArrayList;
import java.util.List;

public class TestListDemo1 {

	public static void main(String[] args) {
		List <Integer> numbers=new ArrayList<>();
		numbers.add(1);
		numbers.add(3);
		numbers.add(4);
		numbers.add(5);
		numbers.add(6);
		numbers.add(1,2);
		numbers.set(3, 30);
		numbers.remove(numbers.indexOf(6));
		numbers.remove(1);
	
		
	System.out.println(numbers);

	}

}
