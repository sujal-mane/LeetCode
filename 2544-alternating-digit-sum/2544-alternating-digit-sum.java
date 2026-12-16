class Solution {
    public int countt(int n){
        if(n==0) return 1;
        return (int)Math.log10(Math.abs(n))+1;
    }
    public int alternateDigitSum(int n) {
         int  count=countt(n);
         int[] arr= new int[count];
         for(int i=count-1 ; i>=0 ; i-- ){
                 arr[i]=n%10;
                   n /=10;
         }
         int ans=0;
         for(int i=0 ; i<count; i++){
            if(i==0) ans = ans+arr[i];
           else if(i%2!=0) ans = ans - arr[i];
            else ans= ans + arr[i];
         }
         return ans;
    }
}