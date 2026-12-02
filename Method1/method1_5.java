import java.util.Scanner;

public class Main{
    public static void main(String[] args){
        Scanner s = new Scanner(System.in);
        int[] stu1 = new int[4];
        int[] stu2 = new int[4];
        int[] stu3 = new int[4];
        int[] total = new int[4];

        
        insert(s,stu1);
        insert(s,stu2);
        insert(s,stu3);


        output(stu1);
        output(stu2);
        output(stu3);
        totalism(stu1,stu2,stu3);
    }
    static void insert(Scanner s, int[] stu){
        int sum = 0;
        for(int i=0;i<3;i++){
            stu[i] = s.nextInt();
            sum = sum + stu[i];
        }
        stu[3] = sum;
    }
    static void output(int[] stu){
        for(int i=0;i<=3;i++){
            System.out.print(stu[i] + " ");
        }
        System.out.println();
    }
    static void totalism(int[] s1,int[] s2,int[] s3){
        for(int i=0;i<4;i++){
            int sum =0;
            sum = s1[i] + s2[i] + s3[i];
            System.out.print(sum+" ");
        }
        System.out.println();
    }

}