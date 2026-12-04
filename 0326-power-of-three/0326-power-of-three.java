class Solution {
    public boolean isPowerOfThree(int n) {

        if(n <= 0) return false;

        long m = 1;

        while(m < n) {
            m = m * 3;
        }

        return m == n;
    }
}