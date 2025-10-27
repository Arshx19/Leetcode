package leetcode;

import java.util.Scanner;

public class ques258 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        System.out.println(addNum(n));

    }

    public static int addNum(int n){
        while(n>=10){
        int sum =0;
        while(n>0){
            sum += n%10;
            n /=10;    
            }
            n = sum;
        }
        return n;

    }
}
