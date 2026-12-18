class Solution {
    public int diagonalSum(int[][] mat) {
        int sum=0;
        int m=mat.length;
        int common=0;
        if(m%2!=0){
             common=mat[m/2][m/2];
        }
       
        for(int i=0;i<m;i++){
        sum+=mat[i][i];
     sum+=mat[i][m-i-1];
            
        }
        return sum-common;
    }
}