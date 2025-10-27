package leetcode;

public class ques896 {
    public static void main(String[] args) {
        int [] nums = {1,2,2,3};
        System.out.println(monotonic(nums));

    }
    public static boolean monotonic(int [] nums){
        int n = nums.length;
        boolean increase = true;
        boolean decrease = true;

        for(int i =0;i<n-1;i++){
            if(nums[i]>nums[i+1]){
                increase = false;
            }
            if(nums[i]<nums[i+1]){
                decrease = false;
            }
        }
        return increase || decrease;
    }
}
