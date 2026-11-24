package com.Exception;

public class Demoe2 {

	public static void main(String[] args) {
	String s1="java";
	System.out.println(s1.length());//4
	String s2="venkatadri";
	try {
	String s4=null;
	System.out.println(s4.length());//null pointer exception,null. dot any operation is npe

	}
	catch(Exception e) {
		//System.out.println(e);//name+description
		//System.err.println(e.getMessage());//description
		//e.printStackTrace();//name +Description+location
		System.out.println(e.toString());//name +description
		
	}
	
	
	System.out.println(s2.charAt(3));//k
	String s3="null";
	System.out.println(s3.length());//4
	 
	}

}
