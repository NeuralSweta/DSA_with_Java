import java.util.Arrays;

public class KK_5_MaxIn2DArray {
    public static void main(String[] args) {
       int[][]arr={
         {23,4,1},
         {18,12,3,9},
         {78,99,34,56},
         {18,12}
    };
    System.out.println(max(arr));
    int []ans = maxIndex(arr);
    System.out.println(Arrays.toString(ans));
}
static int max(int[][]arr){
    int max = Integer.MIN_VALUE;
    for(int row=0;row<arr.length;row++){
        for(int col=0; col<arr[row].length;col++){
            if(arr[row][col]>max){
                max= arr[row][col];
            }
        }
    }
     return max;
}
// Finding Index of maximum value
static int []maxIndex(int[][]arr){
    int max = Integer.MIN_VALUE;
    int maxRow = -1;
    int maxCol = -1;
    for(int row=0;row<arr.length;row++){
        for(int col=0; col<arr[row].length;col++){
            if(arr[row][col]>max){
                max= arr[row][col];
                maxRow = row;
                maxCol= col;
            }
        }
    }
     return new int[] {maxRow, maxCol};
     
}
}

