package com.infosys;

import java.util.Arrays;

public class SortedArray {

	public static  void main(String[] args) {
	int [] arr= {10,65,5,86,27};
	for(int i=0;i<arr.length-1;i++) {
		if(arr[i]>arr[i+1]) {
			System.out.println(Arrays.toString(arr));
		}
	}

	}

}
