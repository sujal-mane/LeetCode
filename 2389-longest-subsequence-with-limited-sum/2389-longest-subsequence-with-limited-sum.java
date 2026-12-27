class Solution {
    public int[] answerQueries(int[] nums, int[] q) {
        Arrays.sort(nums);
        int n=nums.length;
        for(int i=1;i<n;i++){
            nums[i] +=nums[i-1];
        }   
        int[] ans=new int[q.length];
        for(int i=0;i<q.length;i++){
            int h=n-1;
            int l=0;
            while(l<=h){
                int m=l+(h-l)/2;
            //int max=INTEGER.MAX;
         
            if(nums[m]>q[i]) h=m-1;
            else {
                ans[i]=Math.max(ans[i],m+1);
                l=m+1;
            }
            }
            
        }
        return ans;

    }
}