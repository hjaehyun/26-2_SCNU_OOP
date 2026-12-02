import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        String str = s.next();

        while (str.length() > 1) {
            int pos = s.nextInt();
            int idx = (pos >= str.length()) ? str.length() - 1 : pos - 1;

            str = str.substring(0, idx) + str.substring(idx + 1);
            System.out.println(str);
        }
    }
}