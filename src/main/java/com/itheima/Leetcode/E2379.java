package com.itheima.Leetcode;

public class E2379 {

    public static int minimumRecolors(String blocks, int k) {
        char[] s = blocks.toCharArray();
        int minCount = Integer.MAX_VALUE;
        int curCount = 0;

        for (int i = 0; i < s.length; i++) {
            if (s[i] == 'W') {
                curCount++;
            }

            int left = i - k + 1;
            if (left < 0) {
                continue;
            }
            minCount = Math.min(curCount, minCount);
            if (s[left] == 'W') {
                curCount--;
            }
        }
        return minCount;
    }

    public static void main(String[] args) {
        String blocks = "WBBWWBBWBW";
        int k = 7;

        int i = minimumRecolors(blocks, k);
        System.out.println(i);
    }
}
