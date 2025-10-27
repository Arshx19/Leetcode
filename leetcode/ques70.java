import java.util.Scanner;

public class ques70 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        System.out.println(stair(n));
    }
    public static int stair(int n){
        if(n<=2){
            return n;
        }
        int one =2;
        int two=1;
        int res =0;

        for(int i=3;i<=n;i++){
            res = one +two;
            two = one;
            one = res ;
        }
        return res;
    }
}
