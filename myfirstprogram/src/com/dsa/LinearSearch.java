
package com.dsa;

import java.util.Scanner;

public class LinearSearch {

    static int search(int arr[], int key) {

        for (int i = 0; i < arr.length; i++) {

            if (arr[i] == key) {
                return i;
            }
        }

        return -1;
    }

    public static void main(String[] args) {

        int arr[] = {18, 34, 76, 27, 89};

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the key:");
        int key = sc.nextInt();

        System.out.println("Element found at index: " + search(arr, key));

        sc.close();
    }
}
