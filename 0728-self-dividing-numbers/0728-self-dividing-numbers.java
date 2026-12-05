class Solution {
    public List<Integer> selfDividingNumbers(int left, int right) {
        List<Integer> l= new ArrayList<>();
        int n=0;
        int f=0;
        for(int i= left ; i<=right ;i++){
            n=i;
            f=1;
            while(n!=0){
                int k=n%10;
                if(k==0 || i%k!=0){
                    f=0;
                    break;
                }
                n=n/10;
            }
   if(f==1){
    l.add(i);
   }

        }
return l;


    }
}