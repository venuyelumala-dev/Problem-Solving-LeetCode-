class Solution {
    public List<Integer> luckyNumbers(int[][] matrix) {
        List<Integer>list=new ArrayList<>();
        int m=matrix.length;
        int n=matrix[0].length;
        int idx=0;
        for(int i=0;i<m;i++){

int minimum=Integer.MAX_VALUE;
int maximum=Integer.MIN_VALUE;
            for(int j=0;j<n;j++){
                if(minimum>matrix[i][j]){
                    minimum=matrix[i][j];
                    idx=j;
                }
            }
            
            for(int k=0;k<m;k++){
                if(matrix[k][idx]>maximum){
                    maximum=matrix[k][idx];
                }
            }
            if(minimum==maximum){
                list.add(maximum);
            }
        }
        return list;

    }
}