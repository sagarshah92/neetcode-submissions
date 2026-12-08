class Solution {
    public boolean wordBreak(String s, List<String> wordDict) {
        int length = s.length();

        boolean[] dp = new boolean[length+1];
        dp[length]= true;
        
        
        for (int i = length-1; i>=0; i--){
            for(String word: wordDict){
                if(i+word.length()<=length && s.substring(i, i+word.length()).equals(word)){
                    dp[i]= dp[i+word.length()];
                }

                if(dp[i]){
                    break;
                }
            }
        }
        return dp[0];

    }
}
