class Solution {
    public int maxProfit(int[] prices) {
        int n=prices.length;
        int after[]=new int[2];
        for(int i=n-1;i>=0;i--){
            int cur[]=new int[2];
            for(int j=0;j<2;j++){
                if(j==1) {
                    cur[j]=Math.max(after[0]-prices[i],after[1]);
                }
                else{
                    cur[j]=Math.max(after[1]+prices[i],after[0]);
                }
            }
            after=cur;
        }
        return after[1];
    }
}