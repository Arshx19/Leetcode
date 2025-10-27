package leetcode;

import java.util.Scanner;

public class ques215 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n= sc.nextInt();
        int []nums = new int[n];
        for(int i=0;i<n;i++){
            nums[i] = sc.nextInt();
        }
        int k=sc.nextInt();
        System.out.println(kth(nums, k));

    }
    public static int kth(int []nums ,int k){
        int n=nums.length;
        for(int i=0;i<n-1;i++){
            for(int j=0;j<n-1-i;j++){
                if(nums[j]<nums[j+1]){
                    int temp=nums[j];
                    nums[j]= nums[j+1];
                    nums[j+1] = temp;
                }
            }
        }
        return nums[k-1];
    }
}
