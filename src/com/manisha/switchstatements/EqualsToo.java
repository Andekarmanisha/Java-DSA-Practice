package com.manisha.switchstatements;

import java.util.Scanner;

public class EqualsToo {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        String fruit = in.next();
        if (fruit.equals("Mango")) {
            System.out.println("King of fruit");
        }
        if (fruit.equals("Apple")){
            System.out.println("A round red fruit");

        }
    }

}
