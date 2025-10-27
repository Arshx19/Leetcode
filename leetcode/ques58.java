import java.util.Scanner;

public class ques58 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s =sc.nextLine();

        String[] srr = s.split(" ");

        String last = srr[srr.length-1];
        System.out.println(last.length());
    }
}
