package com.collections;
import java.util.Collection;
import java.util.Iterator;
import java.util.ArrayList;


public class TestCollectionDemo4 {

	public static void main(String[] args) {
		Collection <String > boys = new ArrayList<>();
		boys.add("venkat");
		boys.add("sai");
		boys.add("venky");
		boys.add("seaker");
		boys.add("deva");
		boys.add("deva");
		boys.add("deva");
		Iterator<String> itr= boys.iterator();
		while(itr.hasNext()) {
			System.out.println(itr.next());
		}
		
		

	}

}
