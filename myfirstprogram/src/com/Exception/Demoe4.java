
package com.Exception;

import java.util.Scanner;

public class Demoe4 {

    public static void main(String[] args) {

        try {
            System.out.println("Main method Started");

            Scanner sc = new Scanner(System.in);
            System.out.println(0.0/0.0);// nan means not a number
            System.out.println(0.0/0);// nan means not a number
          //  System.exit(0);// in this line  jvm is shutdown next line will doesnt excuted
            
            System.out.println("Enter a number:");
            int a = sc.nextInt();

            System.out.println("Enter b number:");
            int b = sc.nextInt();

            int c = a / b;

            System.out.println("Enter a name:");

            sc.nextLine(); 

            String name = sc.nextLine();

            System.out.println(name.charAt(c));

        } 
        catch (Exception e) {
            System.out.println(e.toString());
        }

        System.out.println("Main method ended");
    }
}
