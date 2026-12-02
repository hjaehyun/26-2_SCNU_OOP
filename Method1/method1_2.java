import java.util.Scanner;

public class Main{
    public static void main(String[] args){
        Scanner s = new Scanner(System.in);
        int su = s.nextInt();
        int sum = 0;
        for(int i=1;i<=su;i++){
            sum = sum + i;
        }
        System.out.print(sum);
    }
}