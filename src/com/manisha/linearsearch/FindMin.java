package com.manisha.linearsearch;

public class FindMin {
    public static void main(String[] args) {
        int[] arr = { 9,6,65,8,2,4};
        System.out.println(min(arr));
    }
    static int min(int[]arr){
        int ans =  arr[2];
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] < ans) {
                ans = arr[i];
            }


        }
        return ans;

    }

}
