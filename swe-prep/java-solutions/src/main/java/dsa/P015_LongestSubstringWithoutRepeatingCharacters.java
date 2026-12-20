package dsa;

import java.util.*;

public class P015_LongestSubstringWithoutRepeatingCharacters {
    // Session A (2026-12-20): Accepted on LeetCode.
    // Time: O(N) | Space: O(min(N, charset))
    // Recode-B (2026-12-22): Write clean sliding window from memory (i = 0, j = 0..n-1).
    public int lengthOfLongestSubstring(String s) {
        if (s == null || s.isEmpty()) return 0;
        if (s.length() == 1) return 1;

        char[] ch = s.toCharArray();
        int count = 1;
        Set<Character> index = new HashSet<>();
        index.add(ch[0]);

        for (int i = 0, j = 1; i <= j && j < s.length(); ) {
            while (index.contains(ch[j])) {
                index.remove(ch[i]);
                i++;
            }
            index.add(ch[j]);
            j++;
            count = Math.max(count, j - i);
        }

        return count;
    }
}
