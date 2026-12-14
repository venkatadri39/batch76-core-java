package com.collections;
import java.util.Collection;
import java.util.ArrayList;

public class TestCollectionDemo2 {

	public static void main(String[] args) {
		Collection <String > boys = new ArrayList<>();
		boys.add("venkat");
		boys.add("sai");
		boys.add("venky");
		boys.add("seaker");
		boys.add("deva");
		boys.add("deva");
		boys.add("deva");
		Collection <String > girls = new ArrayList<>();
		girls.add("trivedha");
		girls.add("vinitha");
		girls.add("sunmdha");
		girls.add("laxmi");
		girls.add("chinni");
		girls.add(null);
		girls.add(null);

		girls.add(null);

		
		
		System.out.println(boys);
		System.out.println(girls);
		System.out.println("**********************");
		
		Collection <String> students = new ArrayList<>();
		students.addAll(boys);
		students.addAll(girls);
	
		boys.clear();
		System.out.println(students);
		System.out.println(boys);
		Collection <String> kids = new ArrayList<>();
		kids.add("manoj");
		System.out.println(students.contains("sai"));
		System.out.println(students.containsAll(boys));
		System.out.println(students.containsAll(kids));
		
		
		
	

	}

}
