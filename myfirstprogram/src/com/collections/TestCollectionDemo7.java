package com.collections;

import java.util.ArrayList;
import java.util.List;

public class TestCollectionDemo7 {

	public static void main(String[] args) {
		List <Integer> numbers=new ArrayList<>();
		System.out.println(numbers.size());
		numbers.add(1);
		numbers.add(2);
		numbers.add(3);
		numbers.add(1,10);

		numbers.add(4);
		numbers.add(2,20);
		System.out.println(numbers);
		System.out.println(numbers.get(5));
		for(int i=0;i<numbers.size();i++) {
			System.out.println(numbers.get(i));
		}
	
		

	}

}
