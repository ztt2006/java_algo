package com.itheima.Leetcode;

import java.util.*;
import java.util.stream.Collectors;

public class E2841 {
    public static long maxSum(List<Integer> nums, int m, int k) {
        long maxSum = 0;
        long curSum = 0;
        Map<Integer, Integer> cnt = new HashMap<>();

        for (int i = 0; i < nums.size(); i++) {
            int val = nums.get(i);
            curSum += val;
            cnt.put(val, cnt.getOrDefault(val, 0) + 1);
            int left = i - k + 1;
            if (left < 0) {
                continue;
            }
            if (cnt.size() >= m) {
                maxSum = Math.max(maxSum, curSum);
            }
            int leftVal = nums.get(left);
            curSum -= leftVal;
            cnt.put(leftVal, cnt.get(leftVal) - 1);
            if (cnt.get(leftVal) == 0) {
                cnt.remove(leftVal);
            }
        }
        return maxSum;
    }

    public static void main(String[] args) {
        int[] nums = {2, 6, 7, 3, 1, 7};
        List<Integer> list = Arrays.stream(nums).boxed().collect(Collectors.toList());
        int m = 3, k = 4;

        long res = maxSum(list, m, k);
        System.out.println(res);
    }
}
