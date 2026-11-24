package com.infosys;

public class demoa1 {

	public static void main(String[] args) {
	int [] arr= {10,20,95,30,48,76};
	int max=arr[0];
	for(int i=1;i<arr.length;i++) {
		if(max <arr[i]) {
			max=arr[i];
			
		}
	}
	System.out.println(max);
	
	}

}
