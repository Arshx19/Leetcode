import java.util.Scanner;

public class ques198{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n= sc.nextInt();
        int []arr = new int[n];
        for(int i=0;i<n;i++){
            arr[i] = sc.nextInt();
        }
        System.out.println(rob(arr, n));

    }
    public static int rob(int []arr,int n){
        int sum=0;
        for(int i=0;i<n;i++){
            if(i%2==0){
                sum+=arr[i];
            }
        }
        return sum;


    }
}