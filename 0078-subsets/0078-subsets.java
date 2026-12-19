class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> ans=new ArrayList<>();
        int n=nums.length;
        int total=1<<n;
        for(int num=0; num<total ;num++){
            List<Integer> list=new ArrayList<>();
            for(int bitIndx=0;bitIndx<n ;bitIndx++){
                int mask=(1<<bitIndx);
                if((num&mask) !=0) list.add(nums[bitIndx]);
            }
            ans.add(list);
        }
        return ans;
 
    }
}