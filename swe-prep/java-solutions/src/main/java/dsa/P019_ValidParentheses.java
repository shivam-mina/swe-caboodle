package dsa;

import java.util.*;

public class P019_ValidParentheses {
    // Session A (2026-12-21): Accepted on LeetCode.
    // Time: O(N) | Space: O(N)
    // Recode-B (2026-12-23): Check corner cases first (empty stack on closing bracket, odd length).
    // Remove outer if (stack.size() > 0) and check `stack.isEmpty() || stack.pop() != '('` inside each case.
    public boolean isValid(String s) {
        if (s == null || s.length() % 2 != 0) return false;
        Deque<Character> stack = new ArrayDeque<>();

        for (char bracket : s.toCharArray()) {
            if (!stack.isEmpty()) {
                switch (bracket) {
                    case ')' -> {
                        if (stack.peek() == '(') stack.pop();
                        else return false;
                    }
                    case ']' -> {
                        if (stack.peek() == '[') stack.pop();
                        else return false;
                    }
                    case '}' -> {
                        if (stack.peek() == '{') stack.pop();
                        else return false;
                    }
                    default -> stack.push(bracket);
                }
            } else {
                stack.push(bracket);
            }
        }

        return stack.isEmpty();
    }
}
