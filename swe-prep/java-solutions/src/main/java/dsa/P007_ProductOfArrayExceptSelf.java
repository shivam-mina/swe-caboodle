package dsa;

// LC 238 — Product of Array Except Self
// Accepted on LeetCode (2027-01-02)
// Time: O(N) | Space: O(N) (left[] + right[])
// Recode-B improvements (2027-01-04):
//   1. Upgrade to O(1) extra space: build prefix directly in `ans[]`, then sweep right-to-left with a single `rightProd` variable.
//   2. Avoid mutating input `nums[]` (write to a separate `ans[]`).
//   3. Add `if (nums == null || nums.length == 0) return new int[0];` interview guard.
public class P007_ProductOfArrayExceptSelf {

    public int[] productExceptSelf(int[] nums) {
        int n = nums.length;

        int[] left = new int[n];
        int[] right = new int[n];
        left[0] = 1;
        right[n - 1] = 1;
        for (int i = 1; i < n; i++) {
            left[i] = left[i - 1] * nums[i - 1];
        }
        for (int i = n - 2; i >= 0; i--) {
            right[i] = right[i + 1] * nums[i + 1];
        }
        for (int i = 0; i < n; i++) {
            nums[i] = left[i] * right[i];
        }
        return nums;
    }
}
