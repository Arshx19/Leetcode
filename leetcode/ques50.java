import java.util.Scanner;

public class ques50 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double x= sc.nextDouble();
        long n = sc.nextLong();
        System.out.println(pow(x, n));
    
    }
    public static double pow(double x,long n){
        if(n<0){
            x =1/x;
            n = -n;
        }
        double res =1.0;
        while (n>0) {
            if((n%2)==1){
                res *=x;
            }
            x*=x;
            n /=2;
        }
        return res;
    }
}
