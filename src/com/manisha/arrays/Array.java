package com.manisha.arrays;

public class Array {
    public static void main(String[] args) {
        //Q : store a roll number
        int a = 34;
        //Q : store a person's name
        String name = "Andekar Manisha";
        //Q : store 5 roll numbers
        int rno1 = 87;
        int rno2 = 45;
        int rno3 = 67;
        //Syntax
        //datatype[] variable_name = new datatype[size];
        //store 5 roll numbers;
//        int[] rnos = new int[5];
//        or directly
//        int[] rnos2 = {34,65,12,76,90};
        int[] ros; // declaration of array.ros is getting defined in the stack
        ros = new int[5]; //actually here object is being created in the memory
//        System.out.println(ros[1]);
        String[] arr = new String[4];
        System.out.println(arr[0]);

    }

}
