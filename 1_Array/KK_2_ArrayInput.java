import java.util.Scanner;
import java.util.Arrays;
public class KK_2_ArrayInput {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int []arr= new int[10];
    System.out.println("Enter the values of array: ");
    for(int i=0 ; i<arr.length; i++){
        arr[i] =sc.nextInt();
    }
    for(int i=0 ; i<arr.length; i++){
    // System.out.print(arr[i]+" ");
}
System.out.println(Arrays.toString(arr));
    //Enhanced for loop
    // for(int num : arr){
    //     System.out.println(num +" ");
    // }

//..... String Input.....
    String []str= new String[5];
    System.out.println("Enter the values of array: ");
    for(int i=0 ; i<str.length; i++){
        str[i] =sc.next();
    }
    
System.out.println(Arrays.toString(str));
    sc.close();
  }  
}
