package BS_Questions;
//https://leetcode.com/problems/peak-index-in-a-mountain-array/description/
public class KK_8_PeakInMountain {
    public static void main(String[] args) {
       int[] arr = {0,10,15,25,5,2,1};
       int peak = peakIndexInMountainArray(arr);
       System.out.println(peak);
    }
    public static int peakIndexInMountainArray(int[] arr) {
        int start =0;
        int end = arr.length-1;

        while(start<end){
            int mid = start+ (end-start)/2;
            if(arr[mid]>arr[mid+1]){
                //you are at dec. part of array, this may be ans but look at left , that's why end != mid-1.
                end = mid;
            }else{
                // you are in asc part of array
                start= mid+1; // because we know that mid+1 > mid
            }
        }
        // in the end , start==end and pointing to largest no because of 2 checks above.
        return start;
    }
}
