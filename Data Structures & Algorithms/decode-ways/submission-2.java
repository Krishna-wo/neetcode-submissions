class Solution{
    String s;
    int n;
    Integer []dp;
    public int numDecodings(String s){
        this.s=s;
         n=s.length();
         dp=new Integer[n+1];
         return f(0);
    }
    int f(int i){
        if(i==n) return 1;
        if(s.charAt(i)=='0') return 0;
        if(dp[i]!=null) return dp[i];
        int ans=f(i+1);
        if(i+1<n){
            int x=(s.charAt(i)-'0')*10 + (s.charAt(i+1)-'0');
            if(x>=10 && x<=26) ans+=f(i+2);
        }
        return dp[i]=
        ans;
    }
}
