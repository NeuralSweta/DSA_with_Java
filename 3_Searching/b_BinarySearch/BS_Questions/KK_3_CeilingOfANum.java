package BS_Questions;
// Ceiling : smallest element in array greater or equal to  target.
public class KK_3_CeilingOfANum{
   public static void main(String[] args) {
    int []arr ={2,3,5,10,15,20,37};
    int target = 14;
    int ceil = ceiling(arr, target);
    System.out.println("The index of the ceiling element is: " +ceil);
    System.out.println("The ceiling element is: "+ arr[ceil] );
   } 
   static int ceiling(int[]arr, int target){
      // if target> greatest number 
      if(target> arr[arr.length-1]){
         return -1;
      }
    int start =0;
    int end = arr.length-1;

while (start<=end) {
    int mid =start+ (end-start)/2;
    
     if(target<arr[mid]){
        end = mid-1;
     }
     else if(target>arr[mid]){
        start= mid +1;
     } else{
         return mid; 
     }
    }
    return start;
   }
}
