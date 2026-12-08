import java.util.Arrays;
import java.util.Scanner;

public class Main {
    static int[] memo = new int[101];

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        sc.close();

        Arrays.fill(memo, -1);
        System.out.println(solve(N));
    }

    public static int solve(int n) {
        if (n == 1) return 1;
        if (n == 2) return 2;

        if (memo[n] != -1) {
            return memo[n];
        }

        return memo[n] = (solve(n - 1) * solve(n - 2)) % 100;
    }
}