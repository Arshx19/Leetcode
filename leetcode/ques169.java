package leetcode;

public class ques169 {
    public static void main(String[] args) {
        int [] nums = {3,2,3};

        System.out.println(majorityElemnet(nums));
    }
    public static int majorityElemnet(int []nums){
        int n = nums.length;
        for(int i =0;i<n;i++){
            int count =0;
            for(int j=0;j<n;j++){
                if(nums[i] == nums[j]){
                    count++;
                }
            }
            if(count>n/2){
                return nums[i];
            }
        }
        return -1;
    }
}

