package BS_Questions;
//Floor : greatest element in array smaller or equal to  target.
public class KK_4_FloorOfANum {
    public static void main(String[] args) {
    int []arr ={2,3,5,10,15,20,37};
    int target = 1;
    int ans = floor(arr, target);
    if(ans == -1) {
            System.out.println("No floor found for " + target);
        } else {
    System.out.println("The index of the floor element is: " +ans);
    System.out.println("The floor element is: "+ arr[ans] );
        }
   } 
   static int floor(int[]arr, int target){
    if(target< arr[0]){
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
    return end;
   }
}


