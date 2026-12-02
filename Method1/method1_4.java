import java.util.Scanner;

public class Main{
    public static void main(String[] args){
        Scanner s = new Scanner(System.in);
        int[] arr = new int[2];
        int rslt = 0;
        for(int i=0;i<2;i++){
            arr[i] = s.nextInt();
        }
        if(arr[0] > arr[1]){
            arr[0] = (arr[0]*arr[0]);
            arr[1] = (arr[1]*arr[1]);
            rslt = arr[0] - arr[1];
        }else{
            arr[0] = (arr[0]*arr[0]);
            arr[1] = (arr[1]*arr[1]);
            rslt = arr[1] - arr[0];
        }
        System.out.print(rslt);
    }
}