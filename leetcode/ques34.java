package leetcode;

import java.util.Arrays;
import java.util.Scanner;

public class ques34 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n= sc .nextInt();
        int []arr = new int[n];
        for(int i=0;i<n;i++){
            arr[i] = sc.nextInt();
        }
        int tar=sc.nextInt();
        int one = first(arr, n, tar);
        int ls = last(arr, one, tar);
        int []arr1 = {one , ls};
        System.out.println(Arrays.toString(arr1));

    }
    public static int first(int []arr,int n,int tar){
        int st = 0;
        int en = arr.length-1;
        int res= -1;
        while(st<=en){
            int mid = st +(en -st)/2;
             
            if(arr[mid] == tar){
                res = mid;
                en = mid-1;
            }
            else if(arr[mid]<tar){
                st =mid +1;
            }
            else{
                en = mid-1;
            }
        }
        return res;
    }
    public static int last(int []arr ,int n,int tar){
        int st = 0;
        int en = arr.length-1;
        int res= -1;
        while(st<=en){
            int mid = st +(en -st)/2;
             
            if(arr[mid] == tar){
                res = mid;
                st = mid+1;
            }
            else if(arr[mid]>tar){
                en =mid -1;
            }
            else{
                st = mid+1;
            }
        }
        return res;
    }
}
