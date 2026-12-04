class Solution {

    static final long Mod = 1_000_000_007;

    static long fastpower(long base, long ex, long mod) {
        long result = 1;
        base %= mod;

        while (ex > 0) {
            if ((ex & 1) == 1)
                result = result * base % mod;

            base = base * base % mod;
            ex >>= 1;
        }

        return result;
    }

    public int getDecimalValue(ListNode head) {

        List<Integer> l = new ArrayList<>();

        ListNode curr = head;

        while (curr != null) {
            l.add(curr.val);
            curr = curr.next;
        }

        long sum = 0;
        int s = l.size();

        for (int i = s - 1; i >= 0; i--) {

            sum += l.get(s - 1 - i) * fastpower(2, i, Mod);
        }

        return (int) sum;
    }
}