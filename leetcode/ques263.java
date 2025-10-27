package leetcode;

import java.util.Scanner;

public class ques263 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        System.out.println(ugly(n));
    }
    public static boolean ugly(int n){
        if(n<=0){
            return false;
        }

        int[] arr = {2,3,5};
        for(int ar:arr){
            while(n%ar==0){
                n/=ar;
            }
        }
        return n==1;
    }
}
