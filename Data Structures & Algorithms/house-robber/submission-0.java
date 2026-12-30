class Solution {
    int []nums;
    int n;
    Integer []dp;
    public int rob(int[] nums) {
        this.nums=nums;
        n=nums.length;
        dp=new Integer[n+1];
        return f(0);
    }
    int f(int i){
        if(i>=n) return 0;
        if(i==n-1) return nums[n-1];
        if(dp[i]!=null) return dp[i];
        int keep=nums[i]+f(i+2);
        int skip=f(i+1);
        return dp[i]=Math.max(keep,skip);
    }
}
