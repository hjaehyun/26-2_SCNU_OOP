import java.util.Scanner;

public class Main{
    public static void main(String[] args){
        Scanner s = new Scanner(System.in);
        int N = s.nextInt();
        splitter(N);
    }
    static void splitter(int num){
        if(num < 1){
            return;
        }
        splitter(num / 2);
        System.out.print(num + " ");
    }
}