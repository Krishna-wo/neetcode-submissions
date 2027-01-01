class Solution {
    Integer []dp;
    public int maxProduct(int[] nums) {
        dp=new Integer[nums.length+1];

        return f(nums,1,nums[0],nums[0],nums[0]);
    }
    int f(int[] nums,int i,int max,int min,int ans) {
        if(i==nums.length) return ans;
        if(dp[i]!=null) return dp[i];
        int a=nums[i]*max;
        int b=nums[i]*min;
        int currMax=Math.max(nums[i],Math.max(a,b));
        int currMin=Math.min(nums[i],Math.min(a,b));
        ans=Math.max(ans,currMax);
        return dp[i]= f(nums,i+1,currMax,currMin,ans);
    }
}