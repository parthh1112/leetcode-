class Solution {
    public int minFallingPathSum(int[][] m) {
        int dp[][] = new int[m.length][m[0].length];
        for(int i=0;i<m.length;i++){
            for(int h=0;h<m[0].length;h++){
                dp[i][h] = -1;
            }
        } 
        for(int i=0;i<m[0].length;i++)dp[0][i] = m[0][i];
        for(int i=1;i<m.length;i++){
            for(int j = 0;j<m[0].length;j++){
                int x = Integer.MAX_VALUE, z = Integer.MAX_VALUE, y = Integer.MAX_VALUE;
                if(i - 1 >= 0 && j + 1 < m[0].length)          x = dp[i - 1][j + 1] + m[i][j];
                if(i - 1 >= 0)                                 y = dp[i - 1][j]     + m[i][j];
                if(i - 1 >= 0 && j - 1 >= 0)                   z = dp[i - 1][j - 1] + m[i][j];
                dp[i][j] = Math.min(x, Math.min(y,z));
            }
        }
        int ans = Integer.MAX_VALUE;
        for(int i = 0; i < m[0].length; i++){
            ans = Math.min(ans, dp[m.length-1][i]);
        }
        return ans;        
    }
}