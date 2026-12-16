class Solution {
    public int maxProfit(int[] prices) {
        int max = prices[prices.length - 1], price = -1;
        for(int i = prices.length - 1; i >= 0; i--){
            if(max >= prices[i]){
                int temp = max - prices[i];
                price = Math.max(temp, price);
            }
            else
                max = prices[i];
        }
        return price;
    }
}