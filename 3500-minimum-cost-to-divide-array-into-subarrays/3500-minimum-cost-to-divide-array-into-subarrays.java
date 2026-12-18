
import java.util.*;
import java.math.BigInteger;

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

    static boolean redundant(Line a, Line b, Line c) {

        BigInteger left = BigInteger.valueOf(b.b - a.b)
                .multiply(BigInteger.valueOf(b.m - c.m));

        BigInteger right = BigInteger.valueOf(c.b - b.b)
                .multiply(BigInteger.valueOf(a.m - b.m));

        return left.compareTo(right) >= 0;
    }

    public long minimumCost(int[] nums, int[] cost, int k) {

        int n = nums.length;

        long[] P = new long[n + 1];
        long[] C = new long[n + 1];

        for (int i = 0; i < n; i++) {
            P[i + 1] = P[i] + nums[i];
            C[i + 1] = C[i] + cost[i];
        }

        long INF = Long.MAX_VALUE / 4;

        long[] prev = new long[n + 1];
        long[] curr = new long[n + 1];

        Arrays.fill(prev, INF);
        prev[0] = 0;

        long answer = INF;

        for (int j = 1; j <= n; j++) {

            Arrays.fill(curr, INF);

            Deque<Line> hull = new ArrayDeque<>();

            for (int i = j; i <= n; i++) {

                int p = i - 1;

                // Insert the previous DP state
                if (prev[p] != INF) {

                    Line line = new Line(
                        -C[p],
                        prev[p]
                    );

                    while (hull.size() >= 2) {

                        Line last = hull.removeLast();
                        Line secondLast = hull.peekLast();

                        if (redundant(secondLast, last, line)) {
                            continue;
                        }

                        hull.addLast(last);
                        break;
                    }

                    hull.addLast(line);
                }

                // Query minimum
                long x = P[i] + (long) k * j;

                while (hull.size() >= 2 &&
                       hull.peekFirst().get(x) >=
                       hull.toArray(new Line[0])[1].get(x)) {

                    hull.removeFirst();
                }

                long minValue = hull.peekFirst().get(x);

                curr[i] = P[i] * C[i]
                        + (long) k * j * C[i]
                        + minValue;
            }

            answer = Math.min(answer, curr[n]);

            long[] temp = prev;
            prev = curr;
            curr = temp;
        }

        return answer;
    }
}
