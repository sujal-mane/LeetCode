class Solution {
    public int[] corpFlightBookings(int[][] b, int n) {
        int[] ans=new int[n];
        for(int i=0;i<b.length;i++){
            int f=b[i][0];
            int l=b[i][1];
            int s=b[i][2];
            ans[f-1] +=s;
          if(l<n)  ans[l] -=s;
        }
        for(int i=1;i<n;i++){
            ans[i] +=ans[i-1];
        }
        return ans;
    }
}