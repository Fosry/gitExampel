package com.leecode;
//返回股票购买的最大利润
public class leecode121 {
    public static void main(String[] args) {
        int[] a = {3,2,6,5,0,3};
        int max = maxProfit(a);
        System.out.println(max);
    }
    public  static int  maxProfit(int[] prices) {
        int maxProfit = 0;
        int min = prices[0];
        for (int i = 0; i < prices.length; i++) {
            if(prices[i] < prices[min]){
                min = i;
            }
            else if(prices[i]-prices[min] > maxProfit){
                maxProfit = prices[i]-prices[min];
            }
        }
        return maxProfit;
    }
}
