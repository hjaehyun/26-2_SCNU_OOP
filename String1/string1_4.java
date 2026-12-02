import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        String str = s.next();
        char target = s.next().charAt(0);
        boolean found = false;
        for (int i = 0; i < str.length(); i++) {
            char c = str.charAt(i);
            if (target==c) {
                System.out.print(i);
                found = true;
                break;
            }
            
        }
        if(found == false){
            System.out.print("No");
        }

    }
}