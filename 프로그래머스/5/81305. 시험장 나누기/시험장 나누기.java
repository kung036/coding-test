class Solution {
    public int solution(int k, int[] num, int[][] links) {
        int n = num.length;

        // 루트 찾기: 누구의 자식도 아닌 노드
        boolean[] isChild = new boolean[n];
        for (int[] l : links) {
            if (l[0] != -1) isChild[l[0]] = true;
            if (l[1] != -1) isChild[l[1]] = true;
        }
        int root = 0;
        for (int i = 0; i < n; i++) if (!isChild[i]) { root = i; break; }

        // 후위 순회 순서 (재귀 대신 반복문, 깊이 10000 대비)
        int[] order = new int[n];
        int[] stack = new int[n];
        int sp = 0, idx = 0;
        stack[sp++] = root;
        while (sp > 0) {
            int cur = stack[--sp];
            order[idx++] = cur;
            if (links[cur][0] != -1) stack[sp++] = links[cur][0];
            if (links[cur][1] != -1) stack[sp++] = links[cur][1];
        }
        // order를 뒤집으면 자식이 부모보다 먼저 나옴

        int lo = 0, hi = 0;
        for (int v : num) { lo = Math.max(lo, v); hi += v; }

        int[] sum = new int[n];
        while (lo < hi) {
            int mid = (lo + hi) / 2;
            int groups = 1;
            for (int i = n - 1; i >= 0; i--) {
                int cur = order[i];
                int l = links[cur][0] == -1 ? 0 : sum[links[cur][0]];
                int r = links[cur][1] == -1 ? 0 : sum[links[cur][1]];
                int total = num[cur] + l + r;
                if (total <= mid) {
                    sum[cur] = total;
                } else if (num[cur] + Math.min(l, r) <= mid) {
                    sum[cur] = num[cur] + Math.min(l, r);
                    groups++;
                } else {
                    sum[cur] = num[cur];
                    groups += 2;
                }
            }
            if (groups <= k) hi = mid;
            else lo = mid + 1;
        }
        return lo;
    }
}