import java.util.Scanner;

public class Main {
    public static int findZero(int n) {
        if (n == 0) {
            return 1; 
        }

        int digit = n % 10; 
        if (digit == 0) {
            return findZero(n / 10); 
        } else {
            return digit * findZero(n / 10); 
        }
    }

    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int a = s.nextInt();
        int b = s.nextInt();
        int c = s.nextInt();

        int rslt = a * b * c;
        System.out.println(findZero(rslt));
    }
}
