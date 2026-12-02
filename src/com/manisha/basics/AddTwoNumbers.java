package com.manisha.basics;

import java.util.Scanner;

public class AddTwoNumbers {
    public static void main(String[] args) {
        // Take input of 2 numbers and print the sum
        Scanner in = new Scanner(System.in);
//        int num1,num2,sum;


        System.out.println("Enter number 1 : ");
        int num1 = in.nextInt();

        System.out.println("Enter number 2 : ");
        int num2 = in.nextInt();
        int sum = num1 + num2;
        System.out.println("The sum = " + sum );


    }
}
