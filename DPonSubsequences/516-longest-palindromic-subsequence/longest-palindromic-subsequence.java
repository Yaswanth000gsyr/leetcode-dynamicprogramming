class Solution {
    public int longestPalindromeSubseq(String s) {
        int n=s.length();
        String s1=new StringBuilder(s).reverse().toString();
        int dp[]=new int[n+1];
        for(int i=1;i<=n;i++){
            int diagonal=0;
            for(int j=1;j<=n;j++){
                int temp=dp[j];
                if(s.charAt(i-1)==s1.charAt(j-1)) dp[j]=diagonal+1;
                else dp[j]=Math.max(dp[j],dp[j-1]);
                diagonal=temp;
            }
        }
        return dp[n];
    }
}