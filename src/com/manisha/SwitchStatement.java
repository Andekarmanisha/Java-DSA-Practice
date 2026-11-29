package com.manisha;

import java.util.Scanner;

public class SwitchStatement {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        String  fruit = in.next();
        switch (fruit) {
            case "Mango" -> System.out.println("A Yellow  colored fruit");
            case "Apple" -> System.out.println("A red colored fruit");
            case "Cherry" -> System.out.println("A red colored, small fruit");
            default -> System.out.println(" YOU ENTERED A INVALID FRUIT!!" +
                    " PLEASE ENTER A VALID FRUIT");
        }

    }
}
