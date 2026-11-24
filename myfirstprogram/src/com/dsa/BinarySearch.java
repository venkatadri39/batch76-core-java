
package com.dsa;

import java.util.Scanner;

public class BinarySearch {

    static int search(int[] arr, int key) {

        int low = 0;//lowest possiable  index---0;
        
        int high = arr.length - 1;//highest possiable index---5

        while (low <= high) {

            int mid = low + (high - low) / 2;//----30

            if (arr[mid] == key) {
                return mid;
            }
            else if (key < arr[mid]) {
                high = mid - 1;//reducing upper bound(search left half)
            }
            else {
                low = mid + 1;//reducing lower bound (search right half)
            }
        }

        return -1;
    }

    public static void main(String[] args) {

        int[] arr = {10, 20, 30, 40, 50};

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the key:");
        int key = sc.nextInt();

        System.out.println("Element found at index: " + search(arr, key));

        sc.close();
    }
}
