class Solution {
    public int minFallingPathSum(int[][] matrix) {
        int[][] dp=new int[matrix.length][matrix[0].length];
          boolean[][] seen = new boolean[matrix.length][matrix[0].length];
        for(int[] row:dp){
            Arrays.fill(row,-1);
        }
        int ans = Integer.MAX_VALUE;

for (int c = 0; c < matrix[0].length; c++) {
    ans = Math.min(ans, solve(matrix, 0, c, dp, seen));
}

return ans;
    }
    public static int solve(int[][] matrix,int r,int c,int[][]dp,boolean[][]seen){
        int m=matrix.length;
        int n=matrix[0].length;
        int INF=1000000;
        if(r>=m||c>=n||c<0){
            return INF;
        }
        if(seen[r][c]){
            return dp[r][c];
        }
        if(r==m-1)return dp[r][c]= matrix[r][c];

        int pos1=solve(matrix,r+1,c-1,dp,seen);
        int pos2=solve(matrix,r+1,c,dp,seen);
        int pos3=solve(matrix,r+1,c+1,dp,seen);
        dp[r][c]=matrix[r][c]+Math.min(pos1,Math.min(pos2,pos3));
        seen[r][c]=true;
        return dp[r][c];
    }
}