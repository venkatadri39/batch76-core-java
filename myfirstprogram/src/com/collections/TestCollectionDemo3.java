package com.collections;
import java.util.Collection;
import java.util.LinkedList;

public class TestCollectionDemo3 {

	public static void main(String[] args) {
		
		
		Collection <String>names = new LinkedList<>();
		names.add("springboot");
		
		if(names.isEmpty()) {
			names.add("java");
			names.add("react");
			
			
			
		}
		System.out.println(names);
		
		Collection<Character> c3= new LinkedList<>();
		c3.add('A');
		
		
		
		Collection<Character> c4= new LinkedList<>();
		c4.add('a');
		System.out.println(c3.hashCode());
		System.out.println(c4.hashCode());
		
		System.out.println(c3.equals(c4));
		
		
		
	System.out.println("*********************************");
		Collection<Integer> c1 = new LinkedList<>();
		c1.add(20);// 31*1+20=51
		c1.add(10);//31*51+10=1591
		System.out.println(c1.hashCode());
		System.out.println(c1);
		Collection<Integer> c2 = new LinkedList<>();
		c2.add(10);//31*1+10=41;
		c2.add(20);//31*41+20=1291
		System.out.println(c2.hashCode());
		System.out.println(c2);
		System.out.println(c1.equals(c2));
		
		

	}

}
