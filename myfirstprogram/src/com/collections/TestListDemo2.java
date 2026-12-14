package com.collections;

import java.util.ArrayList;
import java.util.List;


public class TestListDemo2 {

	public static void main(String[] args) {
		List<String> names = new ArrayList<>();
		names.add("simhadri");
		names.add("deva");
		names.add("venkatadri");
		names.add("geetha");
		names.add(" swetha");
		
		names.add("ravi");
		
names.add(1, "chitti");
System.out.println(names);
names.remove("deva");
System.out.println(names);
System.out.println("************");


		

	}

}
