package BS_Questions;
// wrap around : means if no char larger than target is available return index 0 char.
public class KK_5_SmallestLetterLC {
    public static void main(String[] args) {
        char []letters ={'a','b','c','f','i'};
        char target = 'i';
        char ans = smallestLetterTT(letters, target);
        System.out.println(ans);

    }
    static char smallestLetterTT(char[]letters, char target){
        int start=0;
        int end = letters.length-1;

        while(start<=end){
           int mid = start+ (end-start)/2;
           if(target<letters[mid]){
               end = mid-1;
            }
            else {
               start= mid+1;
           }
        }
        return letters[start% letters.length];
    }
}
