class Solution {
    public boolean carPooling(int[][] trips, int capacity) {
        int[] arr= new int[1002];
        int passenger=0;
        for(int i=0 ; i< trips.length; i++){
            int p=trips[i][0];
            passenger +=p;
            // if()
            int l=trips[i][1];
            int r=trips[i][2];
  
            arr[l] +=p;

           
                arr[r] -=p;
            
            int prv=r;
        }
        for(int i =0 ; i< 1002 ; i++){
            if(i>0) arr[i] +=arr[i-1];
            
            if(arr[i] > capacity) return false; 

        }
return true;
    }
}