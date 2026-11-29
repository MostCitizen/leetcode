class Solution {
    public int maxProfit(int[] prices) {
        int res = 0;
        int buy = 10000;
        for(int i=0;i<prices.length;i++){
            buy = Math.min(buy, prices[i]);
            if(prices[i] - buy > 0){
                res += prices[i] - buy;
                buy = prices[i];
            }
        }
        return res;
    }
}