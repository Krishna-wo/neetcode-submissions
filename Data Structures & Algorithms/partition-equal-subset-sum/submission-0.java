class Solution {
    Boolean[][] dp;
    int[] nums;
    int n;
    public boolean canPartition(int[] nums) {
        this.nums=nums;
        n=nums.length;
        int sum=0;
        for(int x:nums) sum+=x;
        if(sum%2!=0) return false;
        int target=sum/2;
        dp=new Boolean[n][target+1];
        return f(n-1,target);
    }
    boolean f(int i,int k) {
        if(k==0) return true;
        if(i==0) return nums[0]==k;
        if(dp[i][k]!=null) return dp[i][k];
        boolean notTake=f(i-1,k);
        boolean take=false;
        if(nums[i]<=k) take=f(i-1,k-nums[i]);
        return dp[i][k]=take||notTake;
    }
}