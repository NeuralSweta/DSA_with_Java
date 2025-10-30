package ArrayList;
import java.util.Scanner;
import java.util.ArrayList;
public class KK_5_MultiAL {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        ArrayList<ArrayList<String>> list =new ArrayList<>();

        for(int i=0; i<3;i++){
            list.add(new ArrayList<>());
        }
        for(int i=0; i<3;i++){
            for(int j=0; j<3;j++){
                list.get(i).add(sc.next());
            }
    }
    System.out.println(list);
    sc.close();
}
}
