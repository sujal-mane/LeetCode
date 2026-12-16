
import java.util.*;

class Solution {

    static final long MOD = 1_000_000_007;

    public int countKSubsequencesWithMaxBeauty(String s, int k) {

        int[] freq = new int[26];

        // Step 1: Count frequency
        for (char ch : s.toCharArray()) {
            freq[ch - 'a']++;
        }

        // Step 2: Store non-zero frequencies
        List<Integer> list = new ArrayList<>();

        for (int f : freq) {
            if (f > 0) {
                list.add(f);
            }
        }

        if (list.size() < k) return 0;

        // Step 3: Sort in descending order
        Collections.sort(list, Collections.reverseOrder());

        int threshold = list.get(k - 1);

        long ans = 1;
        int remaining = k;
        int total = 0;

        // Step 4: Multiply frequencies greater than threshold
        for (int f : list) {
            if (f > threshold) {
                ans = (ans * f) % MOD;
                remaining--;
            } else if (f == threshold) {
                total++;
            }
        }

        // Step 5: Calculate C(total, remaining)
        long combinations = nCr(total, remaining);

        // Step 6: Multiply threshold^remaining
        long power = fastPow(threshold, remaining);

        ans = (ans * combinations) % MOD;
        ans = (ans * power) % MOD;

        return (int) ans;
    }

    static long nCr(int n, int r) {

        long numerator = 1;
        long denominator = 1;

        for (int i = 0; i < r; i++) {
            numerator = (numerator * (n - i)) % MOD;
            denominator = (denominator * (i + 1)) % MOD;
        }

        return (numerator * fastPow(denominator, MOD - 2)) % MOD;
    }

    static long fastPow(long base, long exp) {

        long result = 1;
        base %= MOD;

        while (exp > 0) {

            if ((exp & 1) == 1) {
                result = (result * base) % MOD;
            }

            base = (base * base) % MOD;
            exp >>= 1;
        }

        return result;
    }
}
