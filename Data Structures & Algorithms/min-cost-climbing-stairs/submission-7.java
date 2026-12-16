class Solution {
    int[] dp ;
    public int minCostClimbingStairs(int[] cost) {
        dp= new int[cost.length];
        Arrays.fill(dp,-1);
        int st0 = dfs(cost,0);
        int st1= dfs(cost, 1);
        
        return Math.min(st0,st1);
    }
    private int dfs(int[] cost, int i){
        if(i>=cost.length) return 0;
        if(dp[i]!=-1) return dp[i];
        int c = cost[i]+Math.min(dfs(cost,i+1),dfs(cost,i+2));
        dp[i]=c;
        return dp[i];                                                        
    }
}
