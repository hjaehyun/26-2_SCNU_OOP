import java.util.Scanner;

public class Main{
    public static void main(String[] args){
        Scanner s = new Scanner(System.in);
        int bac = 1;
        int time = s.nextInt();
        int power = (int) Math.pow(3,time);
        System.out.print(power);

    }
}