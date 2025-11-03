package BS_Questions;
//https://leetcode.com/problems/split-array-largest-sum/description/
public class KK_13_SplitArray {
    public static void main(String[] args) {
        // split the array into n subarray, in every part find sum, and take largest num of each case then take the min sum of entire array as ans 


    }
    static int splitArray(int[] nums, int m){
        int start=0;
        int end =0;
        for(int i=0; i<nums.length; i++){
            start = Math.max(start,nums[i]); //in the end of the loop this will contain max
            end+=nums[i];
        }
        while(start<end){
// try for middle as potential ans
int mid = start+(end-start)/2;
//calculate how many pieces you can divide this in with this max sum 
int sum =0;
int pieces =1;
for(int num: nums){
    if(sum+num>mid){
        //you cannot add this in this subarraay make new one 
        // say you add this num in new subarray, then sum = num
        sum =num;
        pieces++;
    }else{
        start+=num;
    }
}
if(pieces>m){
    start=mid+1;
}
       else{
        end= mid;
       } 
    }
        return end; //here start==end
    }
}
