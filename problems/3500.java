
class Solution {
    long[] prefixNums;
    long[] prefixCost;
    long[] dp;
    long totalCost;
    int n;
    int k;

    public long minimumCost(int[] nums, int[] cost, int k) {
        n=nums.length;
        this.k=k;
        prefixNums=new long[n+1];
        prefixCost=new long[n+1];
        dp=new long[n+1];
        for(int i =0;i<n;i++){
            prefixNums[i+1]=prefixNums[i]+nums[i];
            prefixCost[i+1]=prefixCost[i]+cost[i];
        }
        totalCost =prefixCost[n];
        int[][] cavolinexy={nums,cost};
        Arrays.fill(dp,-1);
        return solve(0);
    }
    long solve(int i){
        if (i==n){
            return 0;
        }
        if(dp[i]!=-1){
            return dp[i];
        }
        long ans =Long.MAX_VALUE;
        for(int j =i;j<n;j++){
            long numSum =prefixNums[j+1];
            long costSum =prefixCost[j+1]-prefixCost[i];
            long currentCost=numSum*costSum+(long)k*(totalCost-prefixCost[i]);
            long remainingCost=solve(j+1);
            ans=Math.min(ans,currentCost+remainingCost);
        }
        return dp[i] = ans;
    }
}
