package leetcode;

public class ques35 {
    public static void main(String[] args) {
        int [] nums ={1,3,5,6};
        int target = 5;
        int k=searchInsert(nums, target);
        System.out.println(k);
    }
    public static int searchInsert(int [] nums,int target){
        for(int i =0;i<nums.length;i++){
            if(nums[i]>= target){
                return i;
            }
        }
        return nums.length;
    }
}
