class Solution {
    int[] coins;
    Integer []dp;
    public int coinChange(int[] coins,int amount) {
        this.coins=coins;
        dp=new Integer[amount+1];
        int ans=f(amount);

        return ans>=1000000?-1:ans;
    }
    int f(int amount){
        if(amount==0) return 0;
        if(amount<0) return 1000000;
        if(dp[amount]!=null) return dp[amount];
        int ans=1000000;
        for(int coin:coins){
            ans=Math.min(ans,1+f(amount-coin));
        }
        return dp[amount]= ans;
    }
}