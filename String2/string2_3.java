import java.util.Scanner;

public class Main {
    public static int countOccurrences(String text, String key) {
int c = 0; for (int i = 0; i + key.length() <= text.length(); i++) if (text.startsWith(key, i)) c++; return c;
    }

    public static int totalOccurrences(String[] words, String key) {
int total = 0; for (String w : words) total += countOccurrences(w, key); return total;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        sc.nextLine();
        for (int tc = 0; tc < t; tc++) {
            int n = sc.nextInt();
            sc.nextLine();
            String[] words = new String[n];
            for (int i = 0; i < n; i++) words[i] = sc.nextLine();
            String key = sc.nextLine();
            System.out.println(totalOccurrences(words, key));
        }
        sc.close();
    }
}
