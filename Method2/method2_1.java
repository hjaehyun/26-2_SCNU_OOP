import java.util.Scanner;

public class Main{
    public static void main(String[] args){
        Scanner s = new Scanner(System.in);
        int fan = s.nextInt();
        int score = s.nextInt();
        int close = 0;
        int difference = 100;

        for(int i=0;i<fan;i++){
            int fscore = s.nextInt();
            int diff = Math.abs(fscore - score); 

            if (diff < difference) {
                difference = diff;
                close = fscore;
            }
        }
        System.out.print(close);
    }
}