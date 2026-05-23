import java.util.Scanner;
public class Learn{
    public static void main(String[] args) {

        System.out.print("Hi,Please enter the number here:");
        try(Scanner in = new Scanner(System.in)){
            // System.out.println(insert.next());
            int id = in.nextInt();
            System.out.println("The number is : "+id);
            float million_num= 111_234; //This is using _ instead of comma
            System.out.println(million_num);

            int a =10;
            int b =20;
            System.out.println("Java"+a+b);
            System.out.println(10+20+"Java");
        }
    }
}
