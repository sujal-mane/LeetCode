
class Solution {
    public long[] findPrefixScore(int[] nums) {

        int n = nums.length;
        long[] arr = new long[n];

        PriorityQueue<Integer> mp =
            new PriorityQueue<>(Collections.reverseOrder());

        int max = 0;
        long sum = 0;

        for (int i = 0; i < n; i++) {

            max = Math.max(max, nums[i]);

            sum += nums[i] + max;

            arr[i] = sum;
        }

        return arr;
    }
}
