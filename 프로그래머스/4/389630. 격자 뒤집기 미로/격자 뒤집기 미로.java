class Solution {
    public int solution(int[][] visible, int[][] hidden, int k) {
        int n = visible.length, m = visible[0].length;
        boolean drop = (n % 2 == 0 && m % 2 == 0);
        final int NEG = Integer.MIN_VALUE / 4;
        int answer = NEG;

        for (int R = 0; R < (1 << n); R++) {
            int cost = Integer.bitCount(R) * k;
            int a = 0;                  // 아직 한 칸도 안 뺀 상태의 최댓값
            int b = drop ? NEG : NEG;   // 한 칸 뺀 상태의 최댓값
            for (int j = 0; j < m; j++) {
                int bestA = NEG, bestB = NEG;
                for (int c = 0; c < 2; c++) {
                    int sum = 0, minOpp = Integer.MAX_VALUE;
                    for (int i = 0; i < n; i++) {
                        int flip = ((R >> i) & 1) ^ c;
                        int v = flip == 1 ? hidden[i][j] : visible[i][j];
                        sum += v;
                        if (((i + j) & 1) == 1) minOpp = Math.min(minOpp, v);
                    }
                    int cc = c * k;
                    bestA = Math.max(bestA, a + sum - cc);
                    if (b > NEG) bestB = Math.max(bestB, b + sum - cc);
                    if (drop && minOpp != Integer.MAX_VALUE)
                        bestB = Math.max(bestB, a + sum - minOpp - cc);
                }
                a = bestA;
                b = bestB;
            }
            int res = drop ? b : a;
            if (res > NEG) answer = Math.max(answer, res - cost);
        }
        return answer;
    }
}