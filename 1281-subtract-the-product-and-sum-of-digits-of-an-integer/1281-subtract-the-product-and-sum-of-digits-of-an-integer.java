class Solution {
    public int subtractProductAndSum(int n) {
        int t= n;
        int sum=0;

        while(n!=0){
  sum = sum + n%10;
  n= n/10;
        }
        int pro=1;
         while(t!=0){
  pro = pro *  (t%10);
  t= t/10;
        }
        return pro-sum;
    }
}