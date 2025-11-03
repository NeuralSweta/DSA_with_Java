package BS_Questions;
//https://leetcode.com/problems/find-in-mountain-array/
public class KK_9_SearchInMountain {
    public static void main(String[] args) {
       int[] arr = {0,10,15,25,5,2,1};
       int peakValue = search(arr,5);
       System.out.println(peakValue);
       
    }
    // search in asc array if not found search in desc
    static int search(int[] arr, int target){
        int peak = peakIndexInMountainArray(arr,target);
       int firstTry = orderAgnosticBS(arr,target,0,peak);
       if(firstTry != -1){
        return firstTry;
       }
       //try to search in second half
     return orderAgnosticBS(arr, target,peak+1,arr.length-1);
    }
    public static int peakIndexInMountainArray(int[] arr,int target) {
        int start =0;
        int end = arr.length-1;

        while(start<end){
            int mid = start+ (end-start)/2;
            if(arr[mid]>arr[mid+1]){
                end = mid;
            }else{
                start= mid+1; 
            }
        }
        return start;
    }
    static int orderAgnosticBS(int[]arr,int target, int start, int end){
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
