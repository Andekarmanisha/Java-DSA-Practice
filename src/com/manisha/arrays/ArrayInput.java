package com.manisha.arrays;

import java.util.Arrays;
import java.util.Scanner;

public class ArrayInput {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        // Arrays of primitives


        int[] arr = new int[5];
        arr[0] = 34;
        arr[1] = 56;
        arr[2] = 29;
        arr[3] = 67;
        //System.out.println(arr[3]);

        //input loops
//        for (int i = 0; i < arr.length; i++) {
//            arr[i] = in.nextInt();
//        }
//        for (int i = 0; i< arr.length; i++) {
//            System.out.println(arr[i] + " ");
//        }
//        for (int i = 0; i< arr.length;i++) {
//            System.out.println(arr[i] + " ");
//        }
//        System.out.println(Arrays.toString(arr));


        //Array of Objects
        String[] str = new String[4];
        for (int i = 0; i < str.length; i++) {
            str[i] = in.next();
        }
        System.out.println(Arrays.toString(str));




    }
}

