class Solution {
    public int uniquePaths(int m, int n) {
        int [][] dp=new int [2][n];
        for(int i=0;i<2;i++){
            for(int j=0;j<n;j++){
                dp[i][j]=1;
            }
        }
            for(int i=0;i<m-1;i++){
                for(int j=1;j<=n-1;j++){
                    dp[1][j]=dp[0][j]+dp[1][j-1];
                    // after putting the value just swap 
                    dp[0][j]=dp[1][j];
                }
            }
            return dp[1][n-1];
        
    }
}