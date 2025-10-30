package ArrayList;
import java.util.Scanner;
import java.util.ArrayList;

public class KK_4_ALExample {
   public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter the List items:");
    ArrayList<Integer> list =new ArrayList<>(10);
    // list.add(55);
    // list.add(57);
    // list.add(58);
    // list.add(60);
    // list.add(65);
    // System.out.println(list);
    // System.out.println(list.contains(43));
    // list.set(0, 1000);
    // System.out.println(list);

    for(int i=0; i<5;i++){
        list.add(sc.nextInt());
    }
    System.out.println(list);
    sc.close();
   } 
}
