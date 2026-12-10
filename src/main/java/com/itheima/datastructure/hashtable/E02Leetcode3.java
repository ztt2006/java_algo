package com.itheima.datastructure.hashtable;

import java.util.HashMap;
import java.util.Map;

public class E02Leetcode3 {
    public static int lengthOfLongestSubstring(String s) {
        Map<Character, Integer> map = new HashMap<>();
        int maxCount = 0;
        int count = 0;
        for (int i = 0; i < s.length(); i++) {
            Character key = s.charAt(i);
            if (map.containsKey(key)) {
                int index = map.get(key);
                i = index + 1;
                map = new HashMap<>();
                count = 0;
            } else {
                map.put(key, i);
                count++;
            }
        }
        return count;
    }

    public static void main(String[] args) {
        String s = "abcabcbb";

        int length = lengthOfLongestSubstring(s);
        System.out.println(length);
    }

}
