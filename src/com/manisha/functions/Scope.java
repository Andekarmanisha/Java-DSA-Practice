package com.manisha.functions;

public class Scope {
    public static void main(String[] args) {
//        int a = 10;
//        int b = 20;

//        System.out.println(a + b);
//        random (29);
//
//    }
//    static void random (int marks) {
//        int num = 502;
//        System.out.println(num);
//        System.out.println(marks);
        int a = 10;
        int b = 20;
        String name = "Manisha";
        {
//            int a = 25; //already initialised outside the block in the same block
            a = 100; // reassign the origin ref variable to some other value
            System.out.println(a);
            int c = 99;
            name = "Maheshwari";
            System.out.println(name);
            //values initialised in this block,will remain in the block
        }
        System.out.println(a);
        System.out.println(name);
        // System.out.println(c);// cannot use outside the block

        //scoping in for loops
        int i;
        for (i = 0; i < 4; i++) {
            System.out.println(i);
            int num = 90;
            a = 10;
        }
        System.out.println(i);
    }
    static void random(int marks) {
        int num = 97;
        System.out.println(num);
        System.out.println(marks);



       }
    }



