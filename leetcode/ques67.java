import java.util.Scanner;

public class ques67 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String a = sc.nextLine();
        String b = sc.nextLine();

        long num1 = Long.parseLong(a,2);
        long num2 = Long.parseLong(b,2);
        long sum = num1+num2;

        String res = Long.toBinaryString(sum);

        System.out.println(res);

    }
}
