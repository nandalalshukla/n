class Solution {
    int[] dp;
    public int climbStairs(int n) {
        dp=new int[n+1];
        return dfs(0,n, dp);
    }
    private int dfs(int i,int n, int[] dp){
        if(i==n) return 1;
        if(i>n) return 0;
        if(dp[i]!=0) return dp[i];
        dp[i]=dfs(i+1,n,dp) + dfs(i+2,n,dp);
        return dp[i];
    }
}
