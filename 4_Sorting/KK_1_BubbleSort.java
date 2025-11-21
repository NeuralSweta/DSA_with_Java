import java.util.Arrays;
public class KK_1_BubbleSort {
    public static void main(String[] args) {
        int[] arr={5,4,3,2,1};
        bubbleSort(arr);
        System.out.println(Arrays.toString(arr));
    }
    static void bubbleSort(int[] arr){
        for(int i=0; i<=arr.length-1;i++){
            boolean swapped= false;
            for(int j=0; j<arr.length-1;j++){
                if(arr[j]<arr[j-1]){
                   // swap
                  int temp= arr[j];
                   arr[j]=arr[j-1];
                   arr[j-1]=temp;
                   swapped = true;
                }
            }
            //if you did not swap for a particular value of i, it means array is sorted , so end program
            if(!swapped){
                break;
            }
        }
    }
    
}
