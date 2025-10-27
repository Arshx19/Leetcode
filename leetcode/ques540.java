package leetcode;

import java.util.Scanner;

public class ques540 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int []nums = new int[n];
        for(int i=0;i<n;i++){
            nums[i] = sc.nextInt();
        }
        System.out.println(single(nums));
    }
    public static int single(int []nums){
        int l = 0;
        int r = nums.length-1;
        while(l<r){
            int mid = l+(r-l)/2;
            if(mid %2==1){
                mid--;
            }
            if(nums[mid] == nums[mid+1]){
                l = mid+2;
            }
            else{
                r=mid;
            }
        }
        return nums[l];

        // int ans = 0;
        // for (int num : nums) {
        //     ans ^= num;   // XOR cancels out duplicates
        // }
        // return ans;
    }
}
