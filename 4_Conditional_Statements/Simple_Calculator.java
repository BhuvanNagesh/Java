import java.util.*;
public class Simple_Calculator {
    public static void main(String args []){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your Choice");
        char ch = sc.next().charAt(0); //string ch = sc.next();
        System.out.println("Enter two Values");
        int a = sc.nextInt();
        int b = sc.nextInt();
        switch(ch){
            case '+':
            int sum = a+b;
            System.out.println("Add = "+sum);
            break;
            case '-':
            int diff = a-b;
            System.out.println("Difference = "+diff);
            break;
            case '*':
            int mult = a*b;
            System.out.println("Product = "+mult);
            break;
            case '/':
            int div = a/b;
            System.out.println("Quotient = "+div);
            break;
            case '%':
            int rem = a%b;
            System.out.println("Remainder = "+rem);
            break;
            default:
            System.out.println("No such Operator");
        }
    }
}
