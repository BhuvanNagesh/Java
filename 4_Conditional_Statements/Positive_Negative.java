import java.util.*;
public class Positive_Negative {
    public static void main (String args[]){
        Scanner sc = new Scanner (System.in);
        System.out.println("Enter a Number");
        int n = sc.nextInt();
        if(n>0){
            System.out.println("The no is Positive");
        }
        else{
            System.out.println("The no is Negative");
        }
    }
}
