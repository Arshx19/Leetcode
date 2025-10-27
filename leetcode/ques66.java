package leetcode;

public class ques66 {
    public static void main(String[] args) {
        int [] digits = {1,2,3};
        int [] c= plusOne(digits);
        for(int i=0;i<c.length;i++){
            System.out.print(c[i] + " ");
        }
    }
    public static int[] plusOne(int [] digits){
        int n =digits.length;
        for(int i=n-1;i>=0;i--){
            if(digits[i]<9){
                digits[i]++;
                return digits;
            }
            digits[i] =0;
            }
        int [] result = new int[n+1];
        result[0] =1;
        return result;

        }
    }

