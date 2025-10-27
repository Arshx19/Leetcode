package leetcode;

public class ques26 {
    public static void main(String[] args) {
        int [] arr = {1,1,2,2};
        int k= removeDuplcate(arr);
        for(int i=0;i<k;i++){
            System.out.print(arr[i] + " ");
        }
    }
    public static int removeDuplcate(int[] nums){
        int k=1;
        for(int i=1;i<nums.length;i++){
            if(nums[i] != nums[i-1]){
            nums[k] = nums[i];
            k++;}
        }
        return k;
    }
}
