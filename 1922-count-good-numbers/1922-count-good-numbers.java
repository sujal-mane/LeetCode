class Solution {
    static long mod=1_000_000_007;
    static long fastp(long base , long exp , long mod){
        long result=1 ;
        base %=mod;
     while(exp >0){
        if((exp & 1)==1) result =(result * base) % mod;
     base= (base * base) % mod;
     exp >>=1;
    }
    return result;
    }
    public int countGoodNumbers(long n) {
        if(n==1) return 5;
        long even= (n+1)/2;
        long odd=n/2;
        long ans= ( fastp(5 ,even, mod) * fastp(4, odd , mod)) % mod ;
        return (int) ans;
        
    }
}