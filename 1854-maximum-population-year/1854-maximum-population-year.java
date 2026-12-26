class Solution {
    public int maximumPopulation(int[][] logs) {
        int[] arr= new int[101];

        for(int i=0 ; i< logs.length ; i++){
            int s =logs[i][0];
            int l=logs[i][1];
            arr[s - 1950] ++;
            arr[l - 1950] --;
    }
    int max=arr[0];
    int maxyear=1950;

    for(int i=1; i < 101 ; i++){
        arr[i] +=arr[i-1];
        if(max< arr[i]){
            max=arr[i];
            maxyear=i + 1950;
        }
    }
    return maxyear;
}
}