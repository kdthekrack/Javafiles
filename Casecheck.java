import java.util.*;

public class Casecheck {
    public static void main(String[] args) {
        try (Scanner in = new Scanner(System.in)) {
            char ch = in.next().trim().charAt(0);

            
            System.out.println(ch);

            if(ch >= 'a' && ch<='z' ){
                System.out.println(ch + "is lower case");
            }
            else{
                System.out.println(ch + "is Uppercase");
            }
        }
    }
}
