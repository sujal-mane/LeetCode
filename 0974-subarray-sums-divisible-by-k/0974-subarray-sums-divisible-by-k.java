class Solution {
    public int subarraysDivByK(int[] nums, int k) {
        int n= nums.length;
        Map<Integer,Integer> mp= new HashMap<>();
        for(int i=1 ; i < n ; i++){
            nums[i] +=nums[i-1];
        }
        mp.put(0,1);
        int c=0 ;
        for(int ele : nums){
           
            int mod=ele % k;
            if (mod < 0) mod +=k; 
            if(mp.containsKey(mod)) c +=mp.get(mod);
            
            if(mp.containsKey(mod)) mp.put(mod , mp.get(mod)+1);
            else mp.put(mod , 1);
        }
        return c;
    }
}