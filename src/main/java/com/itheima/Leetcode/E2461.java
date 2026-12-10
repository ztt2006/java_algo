package com.itheima.Leetcode;

import java.util.HashMap;
import java.util.Map;

public class E2461 {

    public static long maximumSubarraySum(int[] nums, int k) {
        long maxSum = 0;
        long curSum = 0;

        Map<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            curSum += nums[i];
            map.put(nums[i], map.getOrDefault(nums[i], 0) + 1);
            int left = i - k + 1;
            if (left < 0) {
                continue;
            }
            if (map.size() == k) {
                maxSum = Math.max(maxSum, curSum);
            }
            curSum -= nums[left];
            map.put(nums[left], map.get(nums[left]) - 1);
            if (map.get(nums[left]) == 0) {
                map.remove(nums[left]);
            }
        }
        return maxSum;
    }

    public static void main(String[] args) {
        int[] nums = {1, 5, 4, 2, 9, 9, 9};
        int k = 3;

        long l = maximumSubarraySum(nums, k);
        System.out.println(l);
    }
}
