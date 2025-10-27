package leetcode;

import java.util.*;

public class ques162 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int []arr = new int[n];
        for(int i=0;i<n;i++){
            arr[i] =sc.nextInt();
        }
        System.out.println(peak(arr, n));

    }
    public static int peak(int []arr,int n){
        int st =0;
        int en = arr.length-1;
        while(st<en){
            int mid = st + (en-st)/2;

            if(arr[mid]<arr[mid+1]){
                st = mid+1;
            }
            else{
                en = mid;
            }
        }
        return st;
    }
}
