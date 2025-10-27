package leetcode;

import java.util.Scanner;

public class ques278 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n= sc.nextInt();
        int bad = sc.nextInt();


    }
    public static boolean version(int version,int bad){
        return version <=bad;
    }
    public static int badversion(int n){
        int start =1;
        int end = n;
        while(start<end){
            int mid = start + (end-start)/2;
            if(version(n,mid)){
                end = mid;
            }
            else{
                start = mid +1;
            }
        }
        return start;
    }
}
