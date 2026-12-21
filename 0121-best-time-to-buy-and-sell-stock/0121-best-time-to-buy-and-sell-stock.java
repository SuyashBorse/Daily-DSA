class Solution {
    public int maxProfit(int[] prices) {
        int buytime = prices[0];
        int profit = 0;

        for(int i = 1; i < prices.length; i++){
            if(prices[i] < buytime){
                buytime = prices[i];
            }else{
               int currprofit = prices[i] - buytime;
               profit = Math.max(profit, currprofit);
            }
        }
        return profit;
    }
}