package dsa;

import java.util.*;

public class P004_GroupAnagrams {
    // Session A (2026-12-20): Accepted on LeetCode (with syntax lookup).
    // Time: O(N * K log K) | Space: O(N * K)
    // Recode-B (2026-12-22): Write computeIfAbsent + new ArrayList<>(map.values()) from memory;
    // optionally try O(N * K) 26-char frequency key instead of sorting.
    public static String sortString(String str) {
        if (str == null) return "";
        char[] ch = str.toCharArray();
        Arrays.sort(ch);
        return new String(ch);
    }

    public List<List<String>> groupAnagrams(String[] strs) {
        if (strs == null || strs.length == 0) {
            return new ArrayList<>();
        }
        Map<String, List<String>> index = new HashMap<>();
        for (String str : strs) {
            String sortedString = sortString(str);
            if (!index.containsKey(sortedString)) {
                index.put(sortedString, new ArrayList<>());
            }
            index.get(sortedString).add(str);
        }

        List<List<String>> ans = new ArrayList<>();
        index.forEach((key, value) -> ans.add(value));
        return ans;
    }
}
