class Solution {
    int n;
    Integer []dp;
    public int climbStairs(int n) {
        this.n=n;
        dp=new Integer[n+1];
        return f(0);
    }
    int f(int i){
        if(i>n) return 0;

        if(i==n) return 1;
        if(dp[i]!=null) return dp[i];
        return dp[i]=f(i+1)+f(i+2);
        
    }
}
