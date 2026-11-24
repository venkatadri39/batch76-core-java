package com.arrays;

public class ContaingWater {



    public static int maxWater(int[] a) {

        int left = 0;
        int right = a.length - 1;

        int max = 0;

        while (left < right) {

            int height = Math.min(a[left], a[right]);

            int width = right - left;

            int area = height * width;

            max = Math.max(max, area);

            if (a[left] < a[right]) {
                left++;
            } else {
                right--;
            }
        }

        return max;
    }

    public static void main(String[] args) {

        int[] a = {1, 8, 6, 2, 5, 4, 8, 3, 7};

        System.out.println(maxWater(a));
    }
}

	
	

