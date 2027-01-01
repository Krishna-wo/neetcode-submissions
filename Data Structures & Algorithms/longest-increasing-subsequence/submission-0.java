class Solution {
    int nums[];
    Integer[][] dp;
    int n;
    public int lengthOfLIS(int[] nums) {
        this.nums=nums;
        n=nums.length;
        dp=new Integer[n][n+1];
        return f(0,-1);
    }
    int f(int i,int j) {
        if(i==n) return 0;
        if(dp[i][j+1]!=null) return dp[i][j+1];
        int notTake=f(i+1,j);
        int take=0;
        if(j==-1 || nums[i]>nums[j]){
            take=1+f(i+1,i);
        }
        return dp[i][j+1]=Math.max(take,notTake);
    }
}