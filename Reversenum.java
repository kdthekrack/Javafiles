import java.util.*;

public class Reversenum {

    public static void main(String[] args) {
        try(Scanner in = new Scanner(System.in)){
            System.out.print("Enter the number:");
            int n = in.nextInt();
            int ans=0;
            while(n>0){
                int rem = n % 10;
                ans = ans*10 + rem;
                n = n/10;
               
            }
            System.out.println("The reverse of the given number is:"+ans);
        }
    }
    
}
