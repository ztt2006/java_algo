package com.itheima.Leetcode;

public class E1423 {
    public static int maxScore(int[] cardPoints, int k) {
        int n = cardPoints.length;
        int newK = n - k;
        int curSum = 0;
        int minSum = Integer.MAX_VALUE;
        int total = 0;
        if (newK == 0) {
            for (int num : cardPoints) total += num;
            return total;
        }
        for (int i = 0; i < n; i++) {
            total += cardPoints[i];
            curSum += cardPoints[i];
            int left = i - newK + 1;
            if (left < 0) {
                continue;
            }
            minSum = Math.min(minSum, curSum);
            curSum -= cardPoints[left];
        }
        return total - minSum;
    }

    public static void main(String[] args) {
        int[] cardPoints = {1, 2, 3, 4, 5, 6, 1};
        int k = 3;
        int i = maxScore(cardPoints, k);
        System.out.println(i);
    }

}
