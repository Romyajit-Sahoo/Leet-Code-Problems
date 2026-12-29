class Solution {
  public int maxProfit(int[] prices) {
    int maxprf = 0, minprf = Integer.MAX_VALUE , res  ;
    for (int i = 0; i < prices.length; i++) {
     
      if (prices[i] <  minprf) {
        minprf = prices[i];
      }
       res = prices[i] - minprf;
      if(res > maxprf){
        maxprf = res ;
      }
  
    }
    return maxprf;
}}