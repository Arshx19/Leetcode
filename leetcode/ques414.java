package leetcode;
import java.util.*;


public class ques414 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        int []arr = new int[n];
        for(int i = 0;i<n;i++){
            arr[i] =sc.nextInt();
        }
        System.out.print(thirdmax(arr, n));
    }
    public static int thirdmax(int []arr,int n){
        Arrays.sort(arr);
        int count =1;
        for(int i = n-2;i>=0;i--){
            if(arr[i] != arr[i+1]){
                count++;
            }
            if(count==3){
                return arr[i];
            }
        }
        return arr[n-2];
    }
}
