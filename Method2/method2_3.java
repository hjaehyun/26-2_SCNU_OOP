import java.util.Scanner;

public class Main{
    public static void main(String[] args){
        Scanner s = new Scanner(System.in);
        int N = s.nextInt();
        for (long d = 1; d * d <= N; d++) {
            if (N % d == 0) {
                System.out.print(d + " ");
            }
        }
    }
}
