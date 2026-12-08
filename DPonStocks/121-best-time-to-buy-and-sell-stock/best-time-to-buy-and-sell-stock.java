class Solution {
    public int maxProfit(int[] prices) {
        int buyingPrice=Integer.MAX_VALUE;
        int maxprofit=0;
        for(int p:prices){
            if(buyingPrice>p){
                buyingPrice=p;
            }
            else{
                maxprofit=Math.max(maxprofit,p-buyingPrice);
            }
        }
        return maxprofit;
    }
}