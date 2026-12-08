import java.util.Scanner;

public class Main {
    public static String removeChar(String text, String target) {
StringBuilder sb = new StringBuilder(); for (int i = 0; i < text.length(); i++) { String ch = text.substring(i, i + 1); if (!ch.equals(target)) sb.append(ch); } return sb.toString();
    }

    public static boolean isPalindromeAfterRemoval(String text, String target) {
String s = removeChar(text, target); return new StringBuilder(s).reverse().toString().equals(s);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        sc.nextLine();
        for (int tc = 0; tc < t; tc++) {
            String text = sc.nextLine();
            String target = sc.nextLine();
            System.out.println(isPalindromeAfterRemoval(text, target));
        }
        sc.close();
    }
}
