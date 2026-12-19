class Solution {
    public int minBitFlips(int start, int goal) {

        int n=start^goal;
         int c=0;

       for(int i=0; i<32 ; i++){
        int mask=(1<<i);
        if((n&mask)!=0) c++;
       }
        return c;
        
    
    }
}