import java.util.Scanner;

public class Main{
    public static void main(String[] args){
        Scanner s = new Scanner(System.in);
        int N = s.nextInt();
        findit(N);
    }
    static void findit(int num){
        if(num < 1){
            return;
        }
        findit(num - 2);
        System.out.print(num + " ");
    }
}