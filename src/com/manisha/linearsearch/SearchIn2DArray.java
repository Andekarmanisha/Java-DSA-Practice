package com.manisha.linearsearch;

import java.util.Arrays;

import static java.util.Collections.max;

public class SearchIn2DArray {

    public static void main(String[] args) {

        int[][] arr = {
                {22, 33, 48},
                {31, 96},
                {61, 92, 43},
                {54, 76, 89}
        };

        int target = 76;

        int[] ans = search(arr, target);

        System.out.println(Arrays.toString(ans));
//        System.out.println(max(arr));
    }

    static int[] search(int[][] arr, int target) {

        for (int row = 0; row < arr.length; row++) {

            for (int col = 0; col < arr[row].length; col++) {

                if (arr[row][col] == target) {

                    return new int[]{row, col};
                }
            }
        }

        return new int[]{-1, -1};
    }
}
