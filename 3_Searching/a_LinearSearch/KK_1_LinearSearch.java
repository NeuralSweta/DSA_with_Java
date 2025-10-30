public class KK_1_LinearSearch {
    public static void main(String[] args) {
        int[]nums ={23,45,1,3,-23,55,-1,-33};
        int target =55;
        int ans = linearSearch(nums, target);
        System.out.println("The target element is at index: " + ans);
    }
    static int linearSearch(int[]arr, int target){
        if(arr.length==0){
            return -1;
        }
        for(int index=0; index<arr.length;index++){
            int element = arr[index];
            if(element==target){
                return index;
                //  return element;
            }
        }
        return -1;
    }
}
