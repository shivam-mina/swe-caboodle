package dsa;

import java.util.Comparator;
import java.util.PriorityQueue;

// LC 973 — K Closest Points to Origin
// Accepted on LeetCode (2026-12-27)
// Time: O(N log K) | Space: O(K)
// Recode-B improvements: use Integer.compare(b, a) (overflow-safe), drop duplicate distObj boilerplate (or store int[] directly), and use `private static class DistObj`.
public class P053_KClosestPointsToOrigin {

    public int[][] kClosest(int[][] points, int k) {

        Comparator<distObj> comp = (a, b) -> b.getDistance() - a.getDistance();
        PriorityQueue<distObj> maxHeap = new PriorityQueue<>(k, comp);

        for (int i = 0; i < points.length; i++) {
            int x = points[i][0];
            int y = points[i][1];

            int dist = x * x + y * y;
            if (maxHeap.size() >= k) {
                int currMax = maxHeap.peek().getDistance();
                if (currMax > dist) {
                    maxHeap.poll();
                    maxHeap.add(new distObj(dist, points[i]));
                }
            } else {
                maxHeap.add(new distObj(dist, points[i]));
            }
        }

        int[][] ans = new int[k][2];
        for (int i = 0; i < k; i++) {
            ans[i] = maxHeap.poll().getPoint();
        }
        return ans;
    }

    // Nested here (instead of top-level public class) so package `dsa` compiles cleanly
    private static class distObj {
        private int dist;
        private int[] point;

        public distObj(int distance, int[] point) {
            this.dist = distance;
            this.point = point;
        }

        public int getDistance() {
            return dist;
        }

        public int[] getPoint() {
            return point;
        }
    }
}
