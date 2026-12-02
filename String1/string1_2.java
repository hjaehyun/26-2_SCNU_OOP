import java.util.Scanner;
public class Main{
    public static void main(String[] args){
        Scanner s = new Scanner(System.in);

        String word = s.next();
        System.out.println(word.substring(0, 5));
    }
}