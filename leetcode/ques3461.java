package leetcode;

import java.util.*;
;

public class ques3461 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();

        System.out.println(check(s));
        
    }
    public static boolean check(String s){
        int n = s.length();
        int []arr = new int[n];

        for(int i=0;i<n;i++){
            arr[i] = s.charAt(i) - '0';
        }

        while(n>2){
            for(int i=0;i<n-1;i++){
                arr[i] = (arr[i]+arr[i+1])%10;
            }
            n--;
        }
        return arr[0] == arr[1];
    }
}
