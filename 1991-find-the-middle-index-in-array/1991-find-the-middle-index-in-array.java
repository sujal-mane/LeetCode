class Solution {
    public int findMiddleIndex(int[] nums) {
        int n = nums.length;
        int[] pree=new int[n];
        pree[0]=0;
        for(int i=1 ;i < n ; i++){
            pree[i]  = nums[i-1] + pree[i-1];
        }
        int[] suff=new int[n];
        for(int i=n-2 ;i >=0 ; i--){
            suff[i]  = nums[i+1] + suff[i+1];
        }
        for(int i=0 ; i < n ; i++){
            if(pree[i]==suff[i]) return i;
        }
        return -1;
    }
}