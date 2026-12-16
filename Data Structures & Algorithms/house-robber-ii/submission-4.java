class Solution {
    int [] dp;
    public int rob(int[] nums) {
        if(nums.length==0) return 0;
        if(nums.length==1) return nums[0];
        dp= new int[nums.length];
        Arrays.fill(dp,-1);
        int rob1 = dfs(nums,1,nums.length-1);
        Arrays.fill(dp,-1);
        int rob2= dfs(nums,0, nums.length-2);
        return Math.max(rob1, rob2);

    }
    private int dfs(int[] nums, int i, int n){
        if(i>n) return 0;
        if(dp[i]!=-1) return dp[i];
        dp[i]= Math.max(dfs(nums,i+2,n)+nums[i], dfs(nums,i+1,n));
        return dp[i];
    }
}
