import java.util.*;

class Solution {
    static final int MOD = 1_000_000_007;

    public int[] solution(int[] a, int[] s) {
        int[] answer = new int[s.length];
        int offset = 0;

        for (int t = 0; t < s.length; t++) {
            int n = s[t];
            long[][] sums = new long[n][50];  // i에서 끝나는 세포의 합
            int[][] starts = new int[n][50];  // 그 세포의 시작 위치
            int[] size = new int[n];
            int[] dp = new int[n + 1];
            dp[0] = 1;

            for (int i = 0; i < n; i++) {
                long sum = a[offset + i];
                int start = i;

                while (true) {
                    sums[i][size[i]] = sum;
                    starts[i][size[i]++] = start;
                    dp[i + 1] = (dp[i + 1] + dp[start]) % MOD;

                    if (start == 0) break;

                    // 바로 왼쪽에 합이 같은 세포가 있는지 확인
                    int left = start - 1;
                    int next = -1;
                    for (int k = 0; k < size[left]; k++) {
                        if (sums[left][k] == sum) {
                            next = starts[left][k];
                            break;
                        }
                    }
                    if (next == -1) break;

                    start = next;
                    sum *= 2;
                }
            }

            answer[t] = dp[n];
            offset += n;
        }
        return answer;
    }
}