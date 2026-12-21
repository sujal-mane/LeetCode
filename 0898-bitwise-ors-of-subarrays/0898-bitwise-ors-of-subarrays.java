class Solution {
    public int subarrayBitwiseORs(int[] arr) {
        Set<Integer> prv =new HashSet<>();
        Set<Integer> ans= new HashSet<>();
        for(int num : arr){
        Set<Integer> curr= new HashSet<>();
        curr.add(num);
        for(int val : prv){
            curr.add(val | num);

        }
        ans.addAll(curr);

        prv=curr;
        }
        return ans.size();


    }
}