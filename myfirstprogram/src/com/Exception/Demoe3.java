package com.Exception;

public class Demoe3 {

	public static void main(String[] args) {
		System.out.println("main method started");
		int [] arr=new int [4];
		try {
			arr[0]=10;
			arr[1]=20;
			arr[2]=30;
			arr[3]=40;
			arr[4]=50;// index 4 out of array index bound exception
		}
		catch (Exception e) {
			System.out.println(e.toString());
		}
		for(int a:arr) {
			System.out.println(a);
			
		}
		System.out.println("main method ended");
		

	}

}
