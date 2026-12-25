class Solution {
    public int subarraySum(int[] nums, int k) {
        int n=nums.length;
        int c=0;
        for(int i=1;i<n;i++){
            nums[i]+=nums[i-1];

        }
        Map<Integer,Integer> map=new HashMap<>();
        for(int i=0;i<n;i++){
            int ele=nums[i];
            if(ele==k) c++;
             int r=ele-k;
             if(map.containsKey(r)) c+=map.get(r);
             if(map.containsKey(ele)){
                int f=map.get(ele);
                map.put(ele,f+1);
             }
             else map.put(ele,1);

          


        }

          return c;

        
    }
}