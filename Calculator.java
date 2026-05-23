import java.util.*;
public class Calculator {
    public static void main(String[] args) {
        try(Scanner in = new Scanner(System.in)){
            boolean continueCalc = true;
            
                System.out.println("Enter the two numbers");
                int num1 = in.nextInt();
                int num2 = in.nextInt();
            do{ 
                System.out.print("Enter the operator:");
                char op = in.next().charAt(0);
                
                switch(op){
                    case '+':
                        System.out.println("The answer of"+num1+op+num2+" is:"+ (num1+num2));
                        break;
                    case '-':
                        System.out.println("The answer of "+num1+op+num2+" is:" + (num1-num2));
                        break;
                    case '*':
                        System.out.println("The answer of "+num1+op+num2+" is:" + (num1*num2));
                        break;
                    case '/':
                        System.out.println("The answer of "+num1+op+num2+" is:" + (num1/num2));
                        break;
                    case '%':
                        System.out.println("The answer of "+num1+op+num2+" is:" + (num1%num2));
                        break;
                    default:
                        System.out.println("Please Enter the valid operator");
                }
                
                System.out.print("Do you want to perform another operation? (y/n): ");
                char choice = in.next().charAt(0);
                if (choice != 'y' && choice != 'Y') {
                    continueCalc = false;
                }
            } while (continueCalc);
        }
    }
    
}
