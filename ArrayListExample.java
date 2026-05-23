import java.util.*;
public class ArrayListExample {
    public static void main(String[] args) {
        Scanner in  = new Scanner(System.in);
        ArrayList<Integer> list = new ArrayList<>(3);
        // list.add(1);
        // list.add(2);
        // list.add(3);
        System.out.println(list);
        for(int i =0; i<3;i++){
            list.add(in.nextInt());
        }
        System.out.println(list);
        System.out.println(list.contains(2));
        
    }
    
}
