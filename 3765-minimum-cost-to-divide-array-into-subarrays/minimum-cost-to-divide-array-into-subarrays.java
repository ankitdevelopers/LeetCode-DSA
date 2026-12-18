
import java.util.*;

class Solution {

    static class Line {
        long m, b;

        Line(long m, long b) {
            this.m = m;
            this.b = b;
        }

        long get(long x) {
            return m * x + b;
        }
    }

    // Check whether middle line is unnecessary
    boolean obsolete(Line a, Line b, Line c) {
        return (b.b - a.b) * (b.m - c.m)
             >= (c.b - b.b) * (a.m - b.m);
    }

    void addLine(Deque<Line> dq, Line line) {

        while (dq.size() >= 2) {

            Line c = dq.removeLast();
            Line b = dq.peekLast();

            if (obsolete(b, c, line)) {
                continue;
            }

            dq.addLast(c);
            break;
        }

        dq.addLast(line);
    }

    long query(Deque<Line> dq, long x) {

        while (dq.size() >= 2 &&
               dq.peekFirst().get(x) >=
               dq.toArray(new Line[0])[1].get(x)) {

            dq.removeFirst();
        }

        return dq.peekFirst().get(x);
    }

    public long minimumCost(int[] nums, int[] cost, int k) {

        int n = nums.length;

        long[] P = new long[n + 1];
        long[] C = new long[n + 1];

        // Prefix sums
        for (int i = 0; i < n; i++) {
            P[i + 1] = P[i] + nums[i];
            C[i + 1] = C[i] + cost[i];
        }

        long INF = Long.MAX_VALUE / 4;

        // Previous DP layer
        long[] prev = new long[n + 1];
        Arrays.fill(prev, INF);

        prev[0] = 0;

        long answer = INF;

        // Number of subarrays
        for (int t = 1; t <= n; t++) {

            long[] curr = new long[n + 1];
            Arrays.fill(curr, INF);

            Deque<Line> dq = new ArrayDeque<>();

            for (int i = t; i <= n; i++) {

                int j = i - 1;

                // Add new line
                if (prev[j] != INF) {

                    addLine(
                        dq,
                        new Line(-C[j], prev[j])
                    );
                }

                long x = P[i] + (long) k * t;

                // Calculate minimum DP
                if (!dq.isEmpty()) {

                    curr[i] = x * C[i] + query(dq, x);
                }
            }

            answer = Math.min(answer, curr[n]);

            prev = curr;
        }

        return answer;
    }
}
