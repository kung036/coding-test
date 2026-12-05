import java.util.*;
import java.util.function.Function;

class Solution {
    public int solution(int n, Function<Integer, String> submit) {
        int[] cand = init();
        int guess = 1123;
        while (cand.length > 1) {
            String r = submit.apply(guess);
            int key = (r.charAt(0) - '0') * 5 + (r.charAt(3) - '0');
            if (key == 20) return guess;
            cand = filter(cand, guess, key);
            if (cand.length > 1) guess = pick(cand);
        }
        return cand[0];
    }

    // 1~9의 서로 다른 숫자 4개
    static int[] init() {
        int[] t = new int[3024];
        int c = 0;
        for (int x = 1234; x <= 9876; x++) {
            int m = 0;
            for (int v = x; v > 0; v /= 10) m |= 1 << (v % 10);
            if ((m & 1) == 0 && Integer.bitCount(m) == 4) t[c++] = x;
        }
        return t;
    }

    // g: 제출값, s: 비밀번호 후보 -> S*5 + B
    static int score(int g, int s) {
        int m = 1 << (s % 10) | 1 << (s / 10 % 10) | 1 << (s / 100 % 10) | 1 << (s / 1000);
        int st = 0, b = 0;
        for (int i = 0; i < 4; i++, g /= 10, s /= 10) {
            if (g % 10 == s % 10) st++;
            else if ((m >> (g % 10) & 1) == 1) b++;
        }
        return st * 5 + b;
    }

    static int[] filter(int[] cand, int g, int key) {
        return Arrays.stream(cand).filter(s -> score(g, s) == key).toArray();
    }

    // 후보를 가장 잘게 쪼개는 수 선택 (엔트로피 최대)
    static int pick(int[] cand) {
        boolean[] in = new boolean[10000];
        for (int s : cand) in[s] = true;
        double best = Double.MAX_VALUE;
        int res = cand[0];
        int[] cnt = new int[25];
        for (int g = 1000; g <= 9999; g++) {
            Arrays.fill(cnt, 0);
            for (int s : cand) cnt[score(g, s)]++;
            double v = 0;
            for (int c : cnt) if (c > 0) v += c * Math.log(c);
            if (in[g]) v -= cnt[20] * 2 * Math.log(2); // 바로 정답 가능한 수 우대
            if (v < best - 1e-9) {
                best = v;
                res = g;
            }
        }
        return res;
    }
}