import java.util.*;

class Solution {
    public int[] solution(int[][] edges, int[] target) {
        int n = target.length;
        List<Integer>[] child = new List[n];
        for (int i = 0; i < n; i++) child[i] = new ArrayList<>();
        for (int[] e : edges) child[e[0] - 1].add(e[1] - 1);
        for (List<Integer> c : child) Collections.sort(c);

        int[] way = new int[n];
        int[] cnt = new int[n];
        List<Integer> order = new ArrayList<>(); // 숫자가 도착하는 리프 순서

        int need = 0; // 아직 개수가 부족한 리프 수 (3 * cnt < target)
        for (int i = 0; i < n; i++)
            if (child[i].isEmpty() && target[i] > 0) need++;

        while (need > 0) {
            int u = 0;
            while (!child[u].isEmpty()) {
                int next = child[u].get(way[u]);
                way[u] = (way[u] + 1) % child[u].size();
                u = next;
            }
            order.add(u);
            cnt[u]++;
            if (cnt[u] > target[u]) return new int[]{-1};
            if (cnt[u] * 3 >= target[u] && (cnt[u] - 1) * 3 < target[u]) need--;
        }

        int[] remain = target.clone();
        int[] answer = new int[order.size()];
        for (int i = 0; i < answer.length; i++) {
            int u = order.get(i);
            cnt[u]--; // 이 리프에 앞으로 남은 횟수
            for (int v = 1; v <= 3; v++) {
                int r = remain[u] - v;
                if (cnt[u] <= r && r <= 3 * cnt[u]) {
                    answer[i] = v;
                    remain[u] = r;
                    break;
                }
            }
        }
        return answer;
    }
}