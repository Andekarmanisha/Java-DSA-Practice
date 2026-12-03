package com.manisha.arrays;

import java.util.ArrayList;
import java.util.Scanner;

public class ArrayListExample {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        //syntax
        ArrayList<Integer> list = new ArrayList<>(10);
//        list.add(23);
//        list.add(29);
//        list.add(90);
//        list.add(502);
//        list.add(2);
//        list.add(23);
//        list.add(29);
//        list.add(90);
//        list.add(502);
//        list.add(2);
//        list.add(23);
//        list.add(29);
//        list.add(90);
//        list.add(502);
//        list.add(2);
//        list.add(23);
//        list.add(29);
//        list.add(90);
//        list.add(502);
//        list.add(2);
//        list.set(2,0);
//        list.remove(0);

        // input
        for (int i = 0; i < 3; i++) {
            list.add(in.nextInt());

        }
        //get item at any index
        for (int i = 0; i < 3; i++) {
            System.out.println(list.get(i));

        }


        //System.out.println(list.contains(0));
//        System.out.println(list);

    }
}
