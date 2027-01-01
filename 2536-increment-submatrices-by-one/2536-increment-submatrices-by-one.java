class Solution {
    public int[][] rangeAddQueries(int m, int[][] queries) {
        int n=queries.length;
int[][] arr= new int[m][m];
        for (int i = 0; i < m; i++) {
    for (int j = 0; j < m; j++) {
        arr[i][j] =0;
    }
   
}
        for(int i=0 ; i< n ; i++){
            
                int rowi=queries[i][0];
                int coli=queries[i][1];
                int rowj=queries[i][2];
                int colj=queries[i][3];
                for(int row=rowi ; row <=rowj ; row ++){
                  arr[row][coli] +=1;
                }
                 for(int row=rowi ; row <=rowj ; row ++){
                    if(colj+1 < m)
                  arr[row][colj+1] -=1;
                }

            
        }
        for(int i=0 ; i< m ; i++){
            for(int j =1 ; j< m ;j++){
                arr[i][j] +=arr[i][j-1];
            }
        }
        return arr;
    }
}