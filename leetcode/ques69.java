package leetcode;

import java.util.Scanner;

public class ques69 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        System.out.println(root(n));

    }

    public static int root(int n ){
        if(n<=0){
            return 0;
        }
        return (int)Math.sqrt(n);

    }
}
