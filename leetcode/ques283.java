package leetcode;

import java.util.Scanner;

public class ques283 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        int [] nums = new int[n];
        for(int i=0;i<n;i++){
            nums[i]= sc.nextInt();
        }
        zeroes(nums, n);
        for(int i=0;i<n;i++){
            System.out.print(nums[i] +" ");
        }

    }
    public static void zeroes(int [] nums,int n){
        int j=0;
        for(int i=0;i<n;i++){
                if(nums[i] !=0){
                    nums[j] = nums[i];
                    j++;
                }
            }    
        while(j<n){
            nums[j] =0;
            j++;
        }
    }
}
