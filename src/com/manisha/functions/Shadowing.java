package com.manisha.functions;

public class Shadowing {
    static int x = 20; // this will be shadowed at line 8
    public static void main(String[] args) {
        System.out.println(x); // 20
        int x = 48; // the class variable at line 4 is shadowed by this
        System.out.println(x);//48
        fun();
    }
    static void fun () {
        System.out.println(x);
    }

}
