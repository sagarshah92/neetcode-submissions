class Solution {
    public boolean wordBreak(String s, List<String> wordDict) {
        int length = s.length();

        boolean[] dp = new boolean[length+1];
        dp[length]= true;
        
        
        for (int i = length-1; i>=0; i--){
            for(String word: wordDict){
                // System.out.println(i);
                // System.out.println(word);
                // if(i+word.length()<=length){
                //     System.out.println(s.substring(i, i+word.length()));
                // }
                if(i+word.length()<=length && s.substring(i, i+word.length()).equals(word)){
                    // System.out.println("Called");
                    // System.out.println(s.substring(i, i+word.length()));
                    dp[i]= dp[i+word.length()];
                }

                if(dp[i]){
                    break;
                }
            }
        }
        System.out.println(Arrays.toString(dp));

        return dp[0];

    }
}
