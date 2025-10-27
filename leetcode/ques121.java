package leetcode;

import java.util.Scanner;

import Sorting.bubble_sort;
import assingment_3.max_value;

public class ques121 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        int [] prices = new int[n];
        for(int i=0;i<n;i++){
            prices[i] = sc.nextInt();
        }    
        System.out.print(maxprofit(prices, n));

    }
    public static int maxprofit(int [] prices,int n){
        int buy_day = Integer.MAX_VALUE;
        int maxProfit = 0;
        int m = prices.length;
        

        for(int i=0;i<m;i++){
            if(prices[i] < buy_day){
                buy_day = prices[i];
            }
            else{
                maxProfit = Math.max(maxProfit,prices[i] -buy_day); 
            }

        }
        return maxProfit;
    }
}
