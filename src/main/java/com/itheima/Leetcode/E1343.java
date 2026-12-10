package com.itheima.Leetcode;

public class E1343 {

    public static int numOfSubarrays(int[] arr, int k, int threshold) {
        int curSum = 0;
        int count = 0;
        int target = k * threshold;
        for (int i = 0; i < arr.length; i++) {
            curSum += arr[i];
            int left = i - k + 1;
            if (left < 0) {
                continue;
            }
            if (curSum >= target) {
                count++;
            }
            curSum -= arr[left];
        }
        return count;
    }

    public static void main(String[] args) {
        int[] arr = {2, 2, 2, 2, 5, 5, 5, 8};
        int k = 3, threshold = 4;
        int res = numOfSubarrays(arr, k, threshold);
        System.out.println(res);
    }
}
