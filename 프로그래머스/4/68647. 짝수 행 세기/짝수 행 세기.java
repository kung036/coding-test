class Solution {
    public int solution(int[][] a) {
        final int MOD = 10_000_019;
        int r = a.length, c = a[0].length;

        long[][] comb = new long[r + 1][r + 1];
        for (int i = 0; i <= r; i++) {
            comb[i][0] = 1;
            for (int j = 1; j <= i; j++)
                comb[i][j] = (comb[i - 1][j - 1] + comb[i - 1][j]) % MOD;
        }

        long[] dp = new long[r + 1]; // dp[k]: 1의 개수가 홀수인 행이 k개
        dp[0] = 1;

        for (int col = 0; col < c; col++) {
            int ones = 0;
            for (int[] row : a) ones += row[col];

            long[] next = new long[r + 1];
            for (int k = 0; k <= r; k++) {
                if (dp[k] == 0) continue;
                // i: 홀수 행 중 1을 놓는 개수
                for (int i = Math.max(0, ones - (r - k)); i <= Math.min(k, ones); i++) {
                    int nk = k - i + (ones - i);
                    long ways = comb[k][i] * comb[r - k][ones - i] % MOD;
                    next[nk] = (next[nk] + dp[k] * ways) % MOD;
                }
            }
            dp = next;
        }
        return (int) dp[0];
    }
}