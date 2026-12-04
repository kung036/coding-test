import java.util.*;

class Solution {
    public int solution(int[][] grid) {
        int n = grid.length, m = grid[0].length, V = n * m * 2;
        int[][] adj = new int[V][2];
        for (int[] a : adj) { a[0] = -1; a[1] = -1; }

        // 노드: cell*2 + t (t=0: 위쪽 변을 가진 삼각형, t=1: 아래쪽 변을 가진 삼각형)
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                int c = i * m + j, g = grid[i][j];
                int leftOwner = g == 1 ? 0 : 1;   // 왼쪽 변을 가진 삼각형
                // 위쪽 변: 위 칸의 삼각형 1과 연결
                if (i > 0) link(adj, c * 2, ((i - 1) * m + j) * 2 + 1);
                // 왼쪽 변: 왼쪽 칸에서 오른쪽 변을 가진 삼각형과 연결
                if (j > 0) {
                    int gl = grid[i][j - 1];
                    int ro = gl == 1 ? 1 : 0;
                    link(adj, c * 2 + leftOwner, (i * m + j - 1) * 2 + ro);
                }
            }
        }

        boolean[] vis = new boolean[V];
        int[] cnt = new int[n * m];
        int best = 1;
        int[] seq = new int[V * 2];

        // 경로: 차수가 2 미만인 끝점에서 시작
        for (int s = 0; s < V; s++) {
            if (vis[s] || deg(adj, s) == 2) continue;
            int len = 0, prev = -1, cur = s;
            while (cur != -1) {
                vis[cur] = true;
                seq[len++] = cur;
                int nx = adj[cur][0] != prev ? adj[cur][0] : adj[cur][1];
                if (adj[cur][0] == prev && adj[cur][1] == prev) nx = -1;
                prev = cur;
                cur = nx;
            }
            best = Math.max(best, window(seq, len, cnt));
        }
        // 나머지는 사이클
        for (int s = 0; s < V; s++) {
            if (vis[s]) continue;
            int len = 0, prev = -1, cur = s;
            do {
                vis[cur] = true;
                seq[len++] = cur;
                int nx = adj[cur][0] != prev ? adj[cur][0] : adj[cur][1];
                prev = cur;
                cur = nx;
            } while (cur != s);
            for (int k = 0; k < len; k++) seq[len + k] = seq[k];
            best = Math.max(best, window(seq, len * 2, cnt));
        }
        return best;
    }

    void link(int[][] adj, int a, int b) {
        put(adj, a, b);
        put(adj, b, a);
    }

    void put(int[][] adj, int a, int b) {
        if (adj[a][0] == -1) adj[a][0] = b; else adj[a][1] = b;
    }

    int deg(int[][] adj, int v) {
        return (adj[v][0] != -1 ? 1 : 0) + (adj[v][1] != -1 ? 1 : 0);
    }

    // seq[0..len) 에서 같은 칸이 두 번 나오지 않는 가장 긴 연속 구간
    int window(int[] seq, int len, int[] cnt) {
        int best = 0, l = 0;
        for (int r = 0; r < len; r++) {
            int cr = seq[r] / 2;
            cnt[cr]++;
            while (cnt[cr] > 1) { cnt[seq[l] / 2]--; l++; }
            best = Math.max(best, r - l + 1);
        }
        for (int k = l; k < len; k++) cnt[seq[k] / 2]--;
        return best;
    }
}