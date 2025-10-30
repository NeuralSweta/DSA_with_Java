import java.util.Arrays;

public class KK_2_LSearchInString {
    public static void main(String[] args) {
        String name ="Sweta Jha";
        char target ='J';
        System.out.println(search1(name,target));
        System.out.println(Arrays.toString(name.toCharArray()));
    }
    static boolean search1(String str, char target){
        if(str.length()==0){  //str.length() is a method/fxn
            return false;
        }
        for(int i=0; i<str.length();i++){
            if(target==str.charAt(i)){
                return true;
            }
        }
        return false;
    }
//Enhanced for loop
    static boolean search2(String str, char target){
        if(str.length()==0){  //str.length() is a method/fxn
            return false;
        }
        for(char ch: str.toCharArray()){
            if(ch==target){
                return true;
            }
        }
        return false;
    }
}
