import java.util.*;

public class Switch {
    public static void main(String[] args) {
        try(Scanner in = new Scanner(System.in)){
        String w = "Word";
        String L = "Word";

        if( L == w ){
            System.out.println("Yes");

        }

        if(L.equals("Word") ){
            System.out.println("Yes");

        }
        System.out.println("Enter the fruit");
        String fruit = in.next();
        System.out.println("Enter the vegie");
        String vegie = in.next();

        switch( fruit ){
            case "Apple" :
                 System.out.println("It is Apple");
                 break;
            case "Banana" : 
                switch( vegie ){case "Carrot" : System.out.println("It is carrot");break;case "Beetroot" : System.out.println("It is Beetroot");break;}
                

                             
        }


    }
    
    }
}