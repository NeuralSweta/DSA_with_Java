import java.util.Arrays;
public class KK_6_MinIN2DArray {

    public static void main(String[] args) {
       int[][]arr={
         {23,4,1},
         {18,12,3,9},
         {78,99,34,56},
         {18,12}
    };
    System.out.println(min(arr));
    int []ans = minIndex(arr);
    System.out.println(Arrays.toString(ans));
}
static int min(int[][]arr){
    int min = Integer.MAX_VALUE;
    for(int row=0;row<arr.length;row++){
        for(int col=0; col<arr[row].length;col++){
            if(arr[row][col]<min){
                min= arr[row][col];
            }
        }
    }
     return min;
}
// Finding Index of minimum value
static int []minIndex(int[][]arr){
    int min = Integer.MAX_VALUE;
    int minRow = -1;
    int minCol = -1;
    for(int row=0;row<arr.length;row++){
        for(int col=0; col<arr[row].length;col++){
            if(arr[row][col]<min){
                min= arr[row][col];
                minRow = row;
                minCol= col;
            }
        }
    }
     return new int[] {minRow, minCol};
     
}
}

