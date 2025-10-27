package leetcode;

public class ques268 {
    public static void main(String[] args) {
        int [] nums = {3,0,1};
        System.out.println(missingNumber(nums));
    }

    public static int missingNumber(int [] nums){
        int n = nums.length;
        int sum1 = n*(n+1)/2;
        int sum = 0;

        for(int i=0;i<n;i++){
            sum +=nums[i];
        }

        int missed = sum1- sum;
        return missed;
    }
}