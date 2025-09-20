import java.util.*;
public class Income_Tax {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your Income");
        double income = sc.nextDouble();
        double tax;
        if(income < 500000){
            tax = 0;
        }
        else if(income >= 500000 && income <= 1000000){
            tax = (20.0 / 100) * income; // corrected division to use double for accurate calculation
        }
        else{
            tax = (30.0 / 100) * income; // corrected division to use double for accurate calculation
        }
        System.out.println("Your Tax is: " + tax);
    }
}
