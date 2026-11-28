import java.util.*;

class Solution {
    private final Map<Long, Integer> id = new HashMap<>();
    private final List<List<Integer>> g = new ArrayList<>();

    private int node(long x, long y) {
        return id.computeIfAbsent(x * 4_000_000_007L + y, k -> {
            g.add(new ArrayList<>());
            return g.size() - 1;
        });
    }

    public int[] solution(int[][] city, int[][] road) {
        final int INF = Integer.MAX_VALUE;
        Map<Integer, Integer> camera = new HashMap<>(); // 노드 -> 최저 제한속도

        for (int[] a : road) {
            boolean hor = a[1] == a[3];
            int lo = hor ? a[0] : a[1], hi = hor ? a[2] : a[3];
            int fix = hor ? a[1] : a[0];
            int mid = (lo + hi) / 2;

            TreeSet<Integer> pts = new TreeSet<>(List.of(lo, hi, mid));
            for (int[] c : city) {
                int p = hor ? c[0] : c[1], q = hor ? c[1] : c[0];
                if (q == fix && lo <= p && p <= hi) pts.add(p);
            }
            for (int[] b : road) {
                if ((b[1] == b[3]) == hor) continue; // 수직인 도로만
                int p = hor ? b[0] : b[1];
                int bLo = hor ? b[1] : b[0], bHi = hor ? b[3] : b[2];
                if (lo <= p && p <= hi && bLo <= fix && fix <= bHi) pts.add(p);
            }

            int prev = -1;
            for (int p : pts) {
                int cur = hor ? node(p, fix) : node(fix, p);
                if (prev >= 0) {
                    g.get(prev).add(cur);
                    g.get(cur).add(prev);
                }
                prev = cur;
            }
            int m = hor ? node(mid, fix) : node(fix, mid);
            camera.merge(m, a[4], Math::min);
        }

        // 경로상 최저 제한속도를 최대화하는 다익스트라
        int[] best = new int[g.size()];
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> Integer.compare(b[0], a[0]));
        int s = node(city[0][0], city[0][1]);
        best[s] = INF;
        pq.add(new int[]{INF, s});

        while (!pq.isEmpty()) {
            int[] cur = pq.poll();
            int v = cur[0], u = cur[1];
            if (v < best[u]) continue;
            for (int w : g.get(u)) {
                int nv = Math.min(v, camera.getOrDefault(w, INF));
                if (nv > best[w]) {
                    best[w] = nv;
                    pq.add(new int[]{nv, w});
                }
            }
        }

        int[] answer = new int[city.length - 1];
        for (int i = 1; i < city.length; i++) {
            int v = best[node(city[i][0], city[i][1])];
            answer[i - 1] = v == INF ? 0 : v;
        }
        return answer;
    }
}