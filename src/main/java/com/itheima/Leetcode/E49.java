package com.itheima.Leetcode;

import java.util.*;

public class E49 {
    public static List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> map = new HashMap<>();
        List<List<String>> results = new ArrayList<>();


        for (int i = 0; i < strs.length; i++) {
            char[] charArray = strs[i].toCharArray();
            Arrays.sort(charArray);
            String s = new String(charArray);

            if (map.containsKey(s)) {
                List<String> list = map.get(s);
                list.add(strs[i]);
            } else {
                List<String> list = new ArrayList<>();
                list.add(strs[i]);
                map.put(s, list);
            }
        }
        for (List<String> value : map.values()) {
            results.add(value);
        }
        return results;
    }

    public static void main(String[] args) {
        String[] strs = {"eat", "tea", "tan", "ate", "nat", "bat"};

        List<List<String>> results = groupAnagrams(strs);
        System.out.println(results);
    }

}
