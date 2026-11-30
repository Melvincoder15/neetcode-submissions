class Solution {
    public int maxProfit(int[] prices) {
          int smallest = 0;
        int largest =prices[0];
        int profit = 0;
        for (int i=0; i < prices.length;i++) {
            for(int j=0;j < prices.length;j++) {
                if ( smallest < prices[j]) {
                    smallest = prices[i];
                }
                if (largest > prices[j]) {
                    largest = prices[i];
                }
            }
        }
        for (int i = 0; i < prices.length-1; i++) {
            if(prices[i+1] > prices[i] ){
                profit += prices[i+1] - prices[i];
            }

        }
        int prof = largest-smallest;
        if(profit > prof){
            return profit;
        }
        else{
            return prof;
        }
    }
}