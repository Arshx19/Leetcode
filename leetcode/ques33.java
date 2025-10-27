package leetcode;

import java.util.Scanner;

import assingment_3.target_sum;

public class ques33 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n=sc .nextInt();
        int []arr = new int[n];
        for(int i=0;i<n;i++){
            arr[i] = sc.nextInt();
        }
        int tar = sc.nextInt();
        System.out.println(sorted(arr, n, tar));

    }
    public static int sorted(int []arr,int n,int tar){
        int st =0;
        int en =arr.length-1;
        int res = -1;
        while(st<=en){
            int mid = st + (en - st)/2;

            if(arr[mid] == tar){
                return mid;
            }

            if (arr[st] <= arr[mid]) { 

                if (tar >= arr[st] && tar < arr[mid]){
                en = mid - 1;}
                else{
                    st = mid + 1;}
            } 
            else { 
                if (tar > arr[mid] && tar <= arr[en]){
                    st = mid + 1; }
                else{
                    en = mid - 1;}
                }
            }
        
        return res;
    }
}
