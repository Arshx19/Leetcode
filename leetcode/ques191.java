import java.util.Scanner;

public class ques191{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        System.out.println(setbit(n));

    }
    public static int setbit(int n){
        int sum=0;
        int mul=1;
        int count =0;
        while(n>0){
            int rem = n%2;
            sum =sum+rem*mul;
            mul = mul*10;
            n= n/2;
            }
        while(sum>0){
            int dg = sum%10;
            if(dg == 1){
                count++;
            }
            sum/=10;
        }
        return count;
    }
        
}
