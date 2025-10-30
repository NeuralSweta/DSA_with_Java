public class KK_1_BinarySearch {
   public static void main(String[] args) {
    int[]arr= {-5,-2,1,3,44,67,99};
    int target= 44;
    int ans = binarySearch(arr, target);
    System.out.println("The Index of the target element is:" +ans);
   } 
   static int binarySearch(int[]arr, int target){
    int start=0;
    int end = arr.length-1;
    while(start<=end){
    int mid = start+ (end-start)/2;
    if(target>arr[mid]){
        start = mid+1;
    }
    else if(target<arr[mid]){
        end=mid-1;
    }
    else{
        return mid;
    }
   }
   return -1;
}
}
