class Solution {
    Boolean dp[][];
    public String longestPalindrome(String s) {
        int n=s.length(),maxLen=0,sp=0;
        dp=new Boolean[n][n];
        for(int i=0;i<n;i++){
            for(int j=i;j<n;j++){
                if(solve(s,i,j)){
                    if(j-i+1>maxLen){
                        maxLen=j-i+1;
                        sp=i;
                    }
                }
            }
        }
        return s.substring(sp,sp+maxLen);
    }
    boolean solve(String s,int i,int j){
        if(i>=j) return true;
        if(dp[i][j]!=null) return dp[i][j];
        if(s.charAt(i)!=s.charAt(j)) return dp[i][j]=false;
        return dp[i][j]=solve(s,i+1,j-1);
    }
}