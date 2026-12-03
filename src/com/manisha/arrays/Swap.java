package com.manisha.arrays;
import java.util.Arrays;

//import static java.util.Collections.swap;

public class Swap {
    public static void main(String[] args) {
        int [] arr = { 1, 0, 9, 7};
        swap(arr, 1,3);
        System.out.println(Arrays.toString(arr));

    }
    static void swap(int[] arr, int i,int j){
        int temp = arr[1];
        arr[1] = arr[2];
        arr[2] = temp;

    }

}
