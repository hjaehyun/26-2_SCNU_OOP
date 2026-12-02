import java.util.Scanner;

public class Main{
    public static void main(String[] args){
        Scanner s = new Scanner(System.in);
        int count = s.nextInt();
        int minX = 10000;
        int maxX = 0;
        int minY = 10000;
        int maxY = 0;

        for(int i=0;i<count;i++){
            int X = s.nextInt();
            int Y = s.nextInt();

            if (X < minX) minX = X;
            if (X > maxX) maxX = X;
            if (Y < minY) minY = Y;
            if (Y > maxY) maxY = Y;
        }

        int width = maxX - minX;
        int height = maxY - minY;
        System.out.println(width * height);

    }
}
