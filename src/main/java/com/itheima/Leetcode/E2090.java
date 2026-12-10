package com.itheima.Leetcode;

import java.util.ArrayList;
import java.util.Arrays;

public class E2090 {
    public static int[] getAverages(int[] nums, int k) {
        long curSum = 0;
        int newK = k * 2 + 1;
        int n = nums.length;
        int[] res = new int[n];
        Arrays.fill(res, -1);
        for (int i = 0; i < n; i++) {
            curSum += nums[i];
            int left = i - newK + 1;
            if (left < 0) {
                continue;
            }
            res[i - k] = (int) (curSum / newK);
            curSum -= nums[left];
        }
        return res;
    }

    public static void main(String[] args) {
        int[] nums = {7, 4, 3, 9, 1, 8, 5, 2, 6};
        int k = 3;

        int[] averages = getAverages(nums, k);
        System.out.println(Arrays.toString(averages));
    }
}
