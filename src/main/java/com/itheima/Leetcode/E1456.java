package com.itheima.Leetcode;

public class E1456 {

    public static int maxVowels(String s, int k) {
        char[] chars = s.toCharArray();
        int res = 0;
        int cur = 0;
        for (int i = 0; i < chars.length; i++) {
            if (chars[i] == 'a' || chars[i] == 'e' || chars[i] == 'i' || chars[i] == 'o' || chars[i] == 'u') {
                cur++;
            }
            int left = i - k + 1;
            if (left < 0) {
                continue;
            }
            res = Math.max(res, cur);
            char out = chars[left];
            if (out == 'a' || out == 'e' || out == 'i' || out == 'o' || out == 'u') {
                cur--;
            }
        }
        return res;
    }

    public static void main(String[] args) {
        String s = "abciiidef";
        int k = 3;

        int res = maxVowels(s, k);
        System.out.println(res);
    }


}
