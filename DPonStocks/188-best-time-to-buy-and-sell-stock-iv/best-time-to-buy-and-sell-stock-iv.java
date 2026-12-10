class Solution {
    public int maxProfit(int k, int[] prices) {
        int n = prices.length;

        int after[] = new int[2 * k + 1];

        for (int i = n - 1; i >= 0; i--) {
            int cur[] = new int[2 * k + 1];

            for (int j = 2 * k - 1; j >= 0; j--) {

                if (j % 2 == 0) {
                    // Buy
                    cur[j] = Math.max(
                        -prices[i] + after[j + 1],
                        after[j]
                    );
                } else {
                    // Sell
                    cur[j] = Math.max(
                        prices[i] + after[j + 1],
                        after[j]
                    );
                }
            }

            after = cur;
        }

        return after[0];
    }
}