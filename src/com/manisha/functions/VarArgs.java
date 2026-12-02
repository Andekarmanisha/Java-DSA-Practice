package com.manisha.functions;
import java.util.Arrays;

public class VarArgs {
    public static void main(String[] args) {
//        fun(35,98,0,4567,23,899,9,7,23,254);
        multiple(29,2,"Andekar Manisha","Maheshwari");

    }
    static void multiple(int a, int b,String ...v ){
        System.out.println(a);
        System.out.println(b);
        System.out.println(Arrays.toString(v));
    }
//    static void fun(int ...v){
//        System.out.println(Arrays.toString(v));
    }

