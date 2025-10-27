package leetcode;

import java.util.Scanner;

public class ques9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n =sc.nextInt();

        if(pallindrone(n)){
            System.out.println(true);
        }
        else{
            System.out.println(false);
        }
    }
    public static boolean pallindrone(int n){
        int temp = n;
        int sum =0;
        while(n>0){
            int rem = n%10;
            sum = sum*10 +rem;
            n /=10; 
        }
        return temp ==sum;
    }
}
