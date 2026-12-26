class Solution {
    public int numberOfPoints(List<List<Integer>> nums) {
        int[] arr = new int[101];

        for (int i = 0; i < nums.size(); i++) {
            int f = nums.get(i).get(0);
            int l = nums.get(i).get(1);

            arr[f - 1]++;
            arr[l]--;
        }

        int count = 0;

        for (int i = 0; i < 100; i++) {
            if (i > 0) {
                arr[i] += arr[i - 1];
            }

            if (arr[i] > 0) {
                count++;
            }
        }

        return count;
    }
}