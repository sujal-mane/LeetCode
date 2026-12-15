class Solution {
    static long mod=1337;
 static long fastp(long base , long exp , long mod){
    long result=1;
    base %=mod;
    while(exp>0){
        if((exp & 1)==1) result= (result * base)% mod;
        base =(base * base) % mod;
        exp >>=1;
    }
    return result;
 }
    public int superPow(int a, int[] b) {
        
        long result=1;
        for(int i=0 ; i< b.length; i++){
            result=fastp(result , 10 ,mod);
            result=(result * fastp(a ,b[i],mod))% mod;
        }
        return (int)result;
    }
}