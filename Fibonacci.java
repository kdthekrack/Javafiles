import java.util.*;

public class Fibonacci {
    public static void main(String[] args) {
       try( Scanner in = new Scanner(System.in)){
            System.out.println("Enter the value of n:");
            int n = in.nextInt();

            int a =0;
            int b = 1;
            int count = 1;
            System.out.println("The series is:");
            while(count <= n){
                System.out.println(a);
                int temp = b;
                b = b+a;
                a = temp;

                count++;
            }
       }
    }
}
