import java.util.*;
public class Occurencount {
    public static void main(String[] args) {
        System.out.println("Enter the number:");
        try(Scanner in = new Scanner(System.in)){
            int n = in.nextInt();
            int n1 = n;
            System.out.println("Enter the digit to be counted");
            int v = in.nextInt();
            int count = 0;
            while(n1>0){
                int last_digit = n%10;
                if(last_digit==v){
                    count++;
                }
                n1 = n1/10;
            }
            System.out.println("The digit " + v + " occurred " + count + " times in the given number " + n );
        }
    }
    
}
