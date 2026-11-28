class Solution {
    public List<List<Integer>> findDifference(int[] nums1, int[] nums2) {
        List<List<Integer>> ans= new ArrayList<>();

        Set<Integer> s1= new HashSet<>();
        Set<Integer> s2= new HashSet<>();
        for(int a : nums1){
            s1.add(a);
        }
         for(int a : nums2){
            s2.add(a);
        }
        Set<Integer> t1= new HashSet<>(s1);
        Set<Integer> t2= new HashSet<>(s2);
s1.removeAll(t2);
s2.removeAll(t1);

        ans.add(new ArrayList<>(s1));
        ans.add(new ArrayList<>(s2));
  return ans;
    }
}