class Solution {
    public boolean checkSubarraySum(int[] nums, int k) {
     Map<Integer, Integer> mp = new HashMap<>();
        mp.put(0 , -1);
        for(int i =1 ; i<nums.length; i++){
            nums[i] +=nums[i-1];
        }

        for(int i =0 ; i < nums.length; i++){
            int rem = nums[i] % k;
            if(mp.containsKey(rem)){
                if( i - mp.get(rem) >=2) return true;
            }else {
                mp.put(rem , i);
            }
        }
        return false;
    }
}