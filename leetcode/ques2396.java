import java.util.Scanner;

public class ques2396 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n= sc.nextInt();
        int a = sc.nextInt();

        System.out.println(pallindrone(n, a));


    }
    public static int binary(int n,int a){
        int m=1;
        int sum=0;
        while(n>0){
            int rem = n%a;
            sum = sum+rem*m;
            m= m*10;
            n=n/2;
        }
        return sum;
    }
    public static boolean pallindrone(int n,int a){
        int s= binary(n, a);
        String p = String.valueOf(s);
        int left =0;
        int right =p.length()-1;
        boolean pal = true;

        while(left<right){
            if(p.charAt(left) !=p.charAt(right)){
                pal =false;
                break;
            }
            left++;
            right--;
        }
        return pal;
    }
}
