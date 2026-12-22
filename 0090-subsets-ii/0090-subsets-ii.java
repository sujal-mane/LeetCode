class Solution {
    public List<List<Integer>> subsetsWithDup(int[] nums) {
         Arrays.sort(nums);
        int n=nums.length;
        int total= 1 << n;
        List<List<Integer>>  list=new ArrayList<>();
    
        for(int i=0 ; i< total ; i++){
          List<Integer> l =new ArrayList<>();
          for(int indx=0 ; indx< n ; indx++){
            int mask=(1 << indx);
            if((i & mask)!=0){
                l.add(nums[indx]);
            }

          }
          list.add(l);
        }
        Set<List<Integer>> set = new HashSet<>(list);
         List<List<Integer>>  ans=new ArrayList<>();
         for( List<Integer> ar : set){
            ans.add(ar);
         }
         return ans;
       

    }
}