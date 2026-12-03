class Solution {
    static final long MOD = 1_000_000_007L;

    public int solution(int[][] grid, int[] d, int k) {
        int n = grid.length, m = grid[0].length, V = n * m;
        int[] dx = {1, -1, 0, 0}, dy = {0, 0, 1, -1};

        // T[a][b] = 시작 칸 a에서 d 전체를 따라 칸 b에 도착하는 경로 수
        long[][] T = new long[V][V];
        for (int s = 0; s < V; s++) {
            long[] cur = new long[V];
            cur[s] = 1;
            for (int step : d) {
                long[] nxt = new long[V];
                for (int v = 0; v < V; v++) {
                    if (cur[v] == 0) continue;
                    int x = v / m, y = v % m;
                    for (int t = 0; t < 4; t++) {
                        int nx = x + dx[t], ny = y + dy[t];
                        if (nx < 0 || ny < 0 || nx >= n || ny >= m) continue;
                        if (grid[nx][ny] - grid[x][y] != step) continue;
                        int u = nx * m + ny;
                        nxt[u] = (nxt[u] + cur[v]) % MOD;
                    }
                }
                cur = nxt;
            }
            T[s] = cur;
        }

        long[][] R = new long[V][V];
        for (int i = 0; i < V; i++) R[i][i] = 1;
        while (k > 0) {
            if ((k & 1) == 1) R = mul(R, T, V);
            T = mul(T, T, V);
            k >>= 1;
        }

        long ans = 0;
        for (int i = 0; i < V; i++)
            for (int j = 0; j < V; j++) ans = (ans + R[i][j]) % MOD;
        return (int) ans;
    }

    long[][] mul(long[][] A, long[][] B, int V) {
        long[][] C = new long[V][V];
        for (int i = 0; i < V; i++)
            for (int k = 0; k < V; k++) {
                long a = A[i][k];
                if (a == 0) continue;
                for (int j = 0; j < V; j++) C[i][j] = (C[i][j] + a * B[k][j]) % MOD;
            }
        return C;
    }
}