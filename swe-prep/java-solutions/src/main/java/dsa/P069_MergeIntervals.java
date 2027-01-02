package dsa;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

// LC 56 — Merge Intervals
// Session A time-boxed (2027-01-02); reference solution saved for cold Recode-B
// Time: O(N log N) | Space: O(N) (O(log N) sort stack + output list)
// Recode-B focus (2027-01-04): single-loop `curr` pattern (no nested while/i++),
// Integer.compare, List<int[]>, and ans.toArray(new int[0][]).
public class P069_MergeIntervals {

    public int[][] merge(int[][] intervals) {
        if (intervals == null || intervals.length == 0) {
            return new int[0][];
        }

        // Tie-break on end isn't required since we take Math.max(curr[1], next[1])
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));

        List<int[]> ans = new ArrayList<>();
        int[] curr = new int[]{intervals[0][0], intervals[0][1]};
        ans.add(curr);

        for (int i = 1; i < intervals.length; i++) {
            int[] next = intervals[i];
            if (next[0] <= curr[1]) {
                curr[1] = Math.max(curr[1], next[1]);
            } else {
                curr = new int[]{next[0], next[1]};
                ans.add(curr);
            }
        }

        return ans.toArray(new int[0][]);
    }
}
