class Solution {
    public int maxProfit(int[] prices) {
        int n=prices.length;
        int dp[][]=new int[n+1][2];
        for(int i=n-1;i>=0;i--){
            for(int j=0;j<2;j++){
                if(j==1) {
                    dp[i][j]=Math.max(dp[i+1][0]-prices[i],dp[i+1][1]);
                }
                else{
                    dp[i][j]=Math.max(dp[i+1][1]+prices[i],dp[i+1][0]);
                }
            }
        }
        return dp[0][1];
    }
    public static int f(int prices[],int ind,int buy,int dp[][]){
        if(ind==prices.length) return 0;
        if(dp[ind][buy]!=0) return dp[ind][buy];
        int profit=0;
        if(buy==1) {
            profit=Math.max(-prices[ind]+f(prices,ind+1,0,dp),
                        f(prices,ind+1,1,dp));
        }
        else{
            profit=Math.max(prices[ind]+f(prices,ind+1,1,dp),
                        f(prices,ind+1,0,dp));
        }
        return dp[ind][buy]=profit;
    }
}