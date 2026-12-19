class Solution {
    public char findTheDifference(String s, String t) {
        char[] arr = s.toCharArray();
        char ans=0;
        for(char ch : arr){
           ans  ^=ch;
        }
         char[] arr2 = t.toCharArray();
        
        for(char ch : arr2){
           ans  ^=ch;
        }
        return ans;
    }
}