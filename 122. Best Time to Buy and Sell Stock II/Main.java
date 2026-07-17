public class Main{
    public static void main(String[] args){
        int[] prices = {7,1,5,3,6,4};
        Solution solution = new Solution();
        int result = solution.maxProfit(prices);
        System.out.println(result);
    }
}

class Solution {
    public int maxProfit(int[] prices) { 
        int result=0;
        for(int i=1;i<prices.length;i++){
            if(prices[i]>prices[i-1]){
                result+=prices[i]-prices[i-1];
            }
        }
        return result;
        
    }
}