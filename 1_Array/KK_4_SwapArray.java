import java.util.Scanner;
import java.util.Arrays;

public class KK_4_SwapArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the values of array:");
        int []arr= new int[5];
        for(int i=0; i<5;i++){
            arr[i]= sc.nextInt();
        }
        System.out.println("Before swap: " + Arrays.toString(arr));
        swap(arr,0,1);
        System.out.println("After swap: " + Arrays.toString(arr));
         sc.close();
    }
        static void swap(int[]arr, int index0,int index1){
            int temp = arr[index0];
            arr[index0]= arr[index1];
            arr[index1]= temp;
        }
}
