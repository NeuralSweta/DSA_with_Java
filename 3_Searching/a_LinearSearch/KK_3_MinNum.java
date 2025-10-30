public class KK_3_MinNum{
    public static void main(String[] args) {
        int[]arr= {1,3,44,2,4,9};
        System.out.println(min(arr));
    }
    static int min(int[]arr){
        int minNum = arr[0];
        for(int i=0;  i< arr.length;i++){
         if(arr[i]<minNum){
         minNum = arr[i];
        }
    }
    return minNum;
    }
}