import java.util.*;

class Solution {
    public int[] solution(int m, int n, int s, int[][] time_map) {
        final long INF = Long.MAX_VALUE / 2;
        int[] dx = {1, -1, 0, 0}, dy = {0, 0, 1, -1};

        long[][] dist = new long[m][n];
        for (long[] row : dist) Arrays.fill(row, INF);
        dist[0][0] = 0;

        for (int len = 1; len < m * n; len++) {
            long[][] next = new long[m][];
            for (int i = 0; i < m; i++) next[i] = dist[i].clone();

            for (int x = 0; x < m; x++) {
                for (int y = 0; y < n; y++) {
                    if (time_map[x][y] == -1) continue;
                    for (int d = 0; d < 4; d++) {
                        int px = x + dx[d], py = y + dy[d];
                        if (px < 0 || py < 0 || px >= m || py >= n) continue;
                        next[x][y] = Math.min(next[x][y], dist[px][py] + time_map[x][y]);
                    }
                }
            }
            dist = next;

            if (dist[m - 1][n - 1] <= s)
                return new int[]{len, (int) dist[m - 1][n - 1]};
        }
        return new int[0];
    }
}