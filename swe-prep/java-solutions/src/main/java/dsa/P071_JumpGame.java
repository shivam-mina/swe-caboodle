package dsa;

// LC 55 — Jump Game
// Accepted on LeetCode (2026-12-27)
// Time: O(N) | Space: O(1)
public class P071_JumpGame {
    public boolean canJump(int[] nums) {
        if (nums.length == 1) return true;
        int n = nums.length;
        int goal = n - 1;

        for (int i = n - 2; goal >= 0; i--) {
            if (i < 0) {
                if (goal == 0) return true;
                else return false;
            }
            int dist = goal - i;
            if (nums[i] >= dist) {
                goal = i;
            }
        }

        return true;
    }
}
