package com.collections;

import java.util.ArrayList;
import java.util.Collection;

public class TestCollectionDemo6 {

	public static void main(String[] args) {
		Collection <String > fruits=new ArrayList();
		fruits.add("banana");
		fruits.add("watermelon");
		fruits.add("apples");
		fruits.add("grapes");
		fruits.add("orange");
System.out.println(fruits);
System.out.println(fruits.size());//arrays--length,string---lenght(),collections---sze()
// converting collection to array
Object[] fruitsarray=fruits.toArray();
for(Object obj:fruitsarray) {
	System.out.println(obj);
}








Collection <String > vegetables=new ArrayList();
vegetables.add("carrot");
vegetables.add("bringal");
vegetables.add("tomato");
vegetables.add("potato");
vegetables.add("banana");
System.out.println(vegetables);
fruits.retainAll(vegetables);
System.out.println(fruits);

	}

}
