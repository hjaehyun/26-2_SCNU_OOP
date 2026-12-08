import java.util.Scanner;

public class Main {
    public static String trimLeading(String text, String target) {
int i = 0; while (i < text.length() && text.substring(i, i + 1).equals(target)) i++; return text.substring(i);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        sc.nextLine();
        for (int tc = 0; tc < t; tc++) {
            String text = sc.nextLine();
            String target = sc.nextLine();
            String result = trimLeading(text, target);
            if (result.length() == 0) System.out.println("EMPTY");
            else System.out.println(result);
        }
        sc.close();
    }
}
