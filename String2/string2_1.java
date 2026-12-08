import java.util.Scanner;

public class Main {
    public static String afterFirst(String text, String key) {
int position = text.indexOf(key); if (position < 0) return ""; return text.substring(position + key.length());
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        sc.nextLine();
        for (int tc = 0; tc < t; tc++) {
            String text = sc.nextLine();
            String key = sc.nextLine();
            String result = afterFirst(text, key);
            if (result.length() == 0) System.out.println("EMPTY");
            else System.out.println(result);
        }
        sc.close();
    }
}
