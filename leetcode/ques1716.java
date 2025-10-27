package leetcode;

import java.util.Scanner;

public class ques1716 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n= sc.nextInt();
        System.out.println(money(n));
    }
    public static int money(int n){
        int total=0;
        int st =1;
        while(n>0){
            for(int i=0;i<7 && n>0;i++){
                total += st+i;
                n--;
                
            }
            st++;
        }
        return total;
    }
}
