class Solution {
    public boolean divideArray(int[] nums) {

        Map<Integer, Integer> mp = new HashMap<>();

        for(int ele : nums) {
            mp.put(ele, mp.getOrDefault(ele, 0) + 1);
        }

        for(int freq : mp.values()) {
            if(freq % 2 != 0) {
                return false;
            }
        }

        return true;
    }
}