class Solution {
    public boolean hasAlternatingBits(int n) {

        int x = n ^ (n >> 1);

        return (x & (x + 1)) == 0;
    }
}
//n       = 1010
//n >> 1  = 0101
//XOR     = 1111
//For a number consisting entirely of consecutive ones:
 //x & (x +1)==0
 //x + 1 means if it is 1111 after x +1 they will be 10000