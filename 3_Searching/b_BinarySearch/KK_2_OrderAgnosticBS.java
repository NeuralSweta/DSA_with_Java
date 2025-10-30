//"order agnostic" means that the order of elements doesn't matter — the outcome or behavior remains the same regardless of how the elements are arranged.

public class KK_2_OrderAgnosticBS {
    public static void main(String[] args) {
        int[] arr= {-25, -10,-5,5,10,15,20,25};
        int target= 20;
        int ans = binarySearch(arr, target);
        System.out.println("The Index of the target element is:" + ans);
    }
    static int binarySearch(int[]arr, int target){
        int start= 0;
        int end= arr.length-1;

        boolean isAscending= (arr[start]<arr[end]);
        while(start<=end){
        int mid = start+ (end-start)/2;

        if(arr[mid]==target){
            return mid;
        }
        if(isAscending){
          if(arr[mid]>target){
            end= mid-1;
          }
          else if(arr[mid]<target){
            start= mid+1;
          }
      }
    else{
          if(arr[mid]>target){
              start= mid+1;
        }
        else if(arr[mid]<target){
              end= mid-1;
          }
      }
    }
    return -1;
}
}


