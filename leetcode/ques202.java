package leetcode;

import java.util.Scanner;

public class ques202 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        
        if(happy(n)){
            System.out.println(true);
        }
        else{
            System.out.println(false);
        }
        
    }
    public static boolean happy(int n){
        while(n!=1 && n!=4){
            int sum = 0;
            while(n>0){
                int digi = n%10;
                sum += digi * digi;
                n= n/10;
            }
            n= sum;
        }
        return n==1;
    }
}
