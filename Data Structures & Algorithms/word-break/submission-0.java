class Solution{
    List<String> wordDict;
    String s;
    Boolean []dp;
    public boolean wordBreak(String s, List<String> wordDict) {
        this.wordDict=wordDict;
        this.s=s;
        dp=new Boolean[s.length()+1];
        return solve(0);
    }
    boolean solve(int i){
        if(i==s.length()) return true;
        if(dp[i]!=null) return dp[i];
        for(String word : wordDict){
            if(s.startsWith(word,i)){
                if(solve(i+word.length())){
                    return  dp[i]=true;
                }
            }
        }
        return dp[i]=false;
    }
} 