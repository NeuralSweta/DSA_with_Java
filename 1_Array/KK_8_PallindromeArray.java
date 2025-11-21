import java.util.Scanner;

public class KK_8_PallindromeArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int []nums= array(sc);
        displayArray(nums);
        boolean isPalin =isPalindrome(nums);
        if(isPalin){
            System.out.println("The array is palindromic");
        }
        else{
            System.out.println("The array is not palindromic");
        }
        sc.close();
    }
    static int []array(Scanner sc){
        System.out.print("Enter the size of array: ");
        int size = sc.nextInt();
        int []nums= new int[size];
        for(int i=0; i<nums.length;i++){
       System.out.println("Enter the element "+ (i+1) +":");
       nums[i]=sc.nextInt();
        }
        return nums;
    }
    static void displayArray(int []nums){
     for(int i=0; i<nums.length;i++){
        System.out.print(nums[i] + " ");
     }
    }
    static boolean isPalindrome(int []nums){
        int start = 0;
        int end = nums.length-1;
        while(start<end){
            if(nums[start]!=nums[end]){
                return false;    
        }
        start++;
        end--;
    }
        return true;
}
}
