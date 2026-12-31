class Solution {
    String s;
    Boolean dp[][];
    public int countSubstrings(String s) {
        this.s=s;
        int n=s.length();
        int count=0;
        dp=new Boolean[n+1][n+1];
        for(int i=0;i<n;i++){
            for(int j=i;j<n;j++){
                if(solve(i,j)) count++;
            }
        }
        return count;
    }
    boolean solve(int i,int j){
        if(i>=j) return true;
        if(dp[i][j]!=null) return dp[i][j];
        if(s.charAt(i)!=s.charAt(j)) return dp[i][j]=false;
        return dp[i][j]=solve(i+1,j-1);
    }
}
