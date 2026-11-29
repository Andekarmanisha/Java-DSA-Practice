package com.manisha;

import java.sql.SQLOutput;
import java.util.Scanner;

public class SwitchStatement {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
//        String  fruit = in.next();
        int day = in.nextInt();
//        switch (fruit)
//            case "Mango" -> System.out.println("A Yellow  colored fruit");
//            case "Apple" -> System.out.println("A red colored fruit");
//            case "Cherry" -> System.out.println("A red colored, small fruit");
//            default -> System.out.println(" YOU ENTERED A INVALID FRUIT!!" +
//                    " PLEASE ENTER A VALID FRUIT");

        switch (day) {
            case 1, 2, 3, 4, 5 -> System.out.println("Weekday");
            case 6, 7 -> System.out.println("Weekend");
        }

    }
}
