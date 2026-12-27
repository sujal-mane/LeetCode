class Solution {
    public int sumOddLengthSubarrays(int[] arr) {
        int n=arr.length;
        if(n==1) return arr[0];
        for(int i=1 ; i < arr.length; i++){
            arr[i] +=arr[i-1];
        }
        int sum=arr[n-1];
        if(n<=2) return sum;
        for( int odd=3; odd<=n ; odd +=2){
            int l=0;
            int r=odd-1;
            for(int i =r ; i<n ; i++){
                if(l==0) {
                    sum +=arr[i];
                    l++;
                }
                else{
                    sum += arr[i] - arr[l-1];
                    l++;
                }


            }
           
        }
         return sum;
    }
}