package com.manisha.linearsearch;

public class LinearSearchExample {
    public static void main(String[] args) {
        int[] nums = {2, 3, 4, 5, 26, 29, 22, 59};
        int target = 2;
        int ans = linearsearch(nums, target);
        System.out.println(ans);

    }

    //search in the array: return the index if item found
    //otherwise if item not found return -1
    static int linearsearch(int[] arr, int target) {
        if (arr.length == 0) {
            return -1;

        }

        //run a for loop
        for (int index = 0; index < arr.length; index++) {
            //check for element at every index if it is = target
            int element = arr[index];
            if (element == target) {
                return index;
            }


        }
        // this line will execute if none of the retur statements above executed
        //hence the target not found
        return -1;
    }
}

