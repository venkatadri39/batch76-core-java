package com.collections;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class TestListDemo3 {

	public static void main(String[] args) {
		List<String> names = new ArrayList<>();
		names.add("simhadri");
		names.add("deva");
		names.add("venkatadri");
		names.add("geetha");
		names.add(" swetha");
		
		names.add("ravi");
		
		System.out.println(names);
		List <String> subnames		=names.subList(2, 5);
		// from index ,inclusive,and to index,exclusive
		System.out.println(subnames);
		subnames.add("royal");
		System.out.println(subnames);
		System.out.println(names);
		names.sort(Comparator.naturalOrder());
		System.out.println(names);
		names.sort(Comparator.reverseOrder());
		System.out.println(names);

	}

}
