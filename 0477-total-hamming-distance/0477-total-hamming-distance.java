class Solution {
    public int totalHammingDistance(int[] nums) {
        int n=nums.length;
        int ans=0;
        for(int i=0 ; i< 32 ; i++){
            int one=0;
            
            for(int j=0 ; j < n ; j++){
                if( (nums[j] & (1 << i))!=0){
                    one ++;
                }


            }
            int zero= n - one;
            ans += zero * one;
        }
        return ans;
    }
}