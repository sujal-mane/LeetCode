
class Solution {

    public boolean Novel(String s) {
        char[] arr = s.toCharArray();

        Set<Character> set = new HashSet<>();

        set.add('a');
        set.add('e');
        set.add('i');
        set.add('o');
        set.add('u');

        int n = arr.length;

        if(n == 0) return false;

        boolean ss = set.contains(arr[0]);
        boolean ll = set.contains(arr[n-1]);

        return ss && ll;
    }

    public int[] vowelStrings(String[] words, int[][] queries) {

        int[] arr = new int[words.length];

        for(int i = 0; i < words.length; i++){
            boolean isNovel = Novel(words[i]);

            if(isNovel){
                arr[i] = 1;
            } else {
                arr[i] = 0;
            }
        }

        // Prefix sum
        for(int i = 1; i < arr.length; i++){
            arr[i] += arr[i-1];
        }

        int[] ans = new int[queries.length];

        for(int i = 0; i < queries.length; i++){

            int f = queries[i][0];
            int l = queries[i][1];

            if(f == 0)
                ans[i] = arr[l];
            else
                ans[i] = arr[l] - arr[f-1];
        }

        return ans;
    }
}
