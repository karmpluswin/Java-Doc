package com.backend.roughwork;

import java.lang.reflect.Array;
import java.util.Arrays;

public class Method {

    public static void str(int[] nums) {
        nums[0] = 99;
        System.out.println(Arrays.toString(nums));
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5};
        str(arr);
    }
}
