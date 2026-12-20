class Solution {
    public boolean hasAlternatingBits(int n) {
        
        int prv=-1;
        int curr=0;
        int check=0;
        while( n!=0){
            curr =( n & 1);
           
            if( prv!=-1 && prv==curr ) return false;
            prv=curr;
            n >>=1;
        }
        return true;
    }
}