package com.itheima.Leetcode;

public class E643 {

    public static double findMaxAverage(int[] nums, int k) {
        int maxCount = Integer.MIN_VALUE;
        int curCount = 0;

        for (int i = 0; i < nums.length; i++) {
            curCount += nums[i];
            int left = i - k + 1;
            if (left < 0) {
                continue;
            }
            maxCount = Math.max(curCount, maxCount);
            curCount -= nums[left];
        }
        return maxCount * 1.0 / k;
    }

    public static void main(String[] args) {
        int[] nums = {1, 12, -5, -6, 50, 3};
        int k = 4;

        double maxAverage = findMaxAverage(nums, k);
        System.out.println(maxAverage);
    }
}
