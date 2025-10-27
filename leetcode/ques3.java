import java.util.Scanner;

public class ques3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        System.out.println(substring(s));

    }
    public static int substring(String s ){
        int []frq = new int[256];
        int left = 0;
        int max =0;

        for(int right =0;right<s.length();right++){
            char c = s.charAt(right);
            frq[c]++;
            while (frq[c]>1) {
                frq[s.charAt(left)]--;
                left++;
            }
            max = Math.max(max, right-left+1);
        }

        return max;
    }
}
