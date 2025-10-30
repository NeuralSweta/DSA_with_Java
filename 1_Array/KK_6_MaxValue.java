import java.util.Scanner;
public class KK_6_MaxValue {
    // public static void main(String[] args) {
        // int[]arr={1,2,3,4,5};
        // System.out.println(max(arr));
    // }
//     static int max(int[]arr){
//         int maxVal = arr[0];
//         for(int i=0;i<arr.length;i++){
//             if(arr[i]>maxVal){
//                 maxVal=arr[i];
//             }
//         }
//         return maxVal;
//     }
// }

//  ....Taking userInput....
public static void main(String[] args) {
 Scanner sc =new Scanner(System.in);
 System.out.println("Enter 5 numbers:");
        int[] arr= new int[5];
        for(int i=0;i<arr.length;i++){
            arr[i]= sc.nextInt();
        }
        System.out.println("Maximum Value in the Array is " + max(arr));
        // System.out.println("Maximum Value in Range in the Array is " + maxRange(arr,1,3));
        sc.close();
    }
    static int max(int[]arr){
    //static int maxRange(int[]arr, int start, int end){ //for max in range , put i=start; i<= end
    int maxVal = arr[0];
    // ...edge cases : arraybeing null...
    // if(end>start){return -1;}
    // if(arr==null){return -1;}
    // int maxVal = arr[start];
        for(int i=0;i<arr.length;i++){
        // for(int i=start;i<=end;i++){
            if(arr[i]>maxVal){
                maxVal=arr[i];
            }
        }
        return maxVal;
        
    
    }
}

