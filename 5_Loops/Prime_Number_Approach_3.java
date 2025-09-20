/*
 * Using the concept where prime number is a number having only 2 factors 1 and itself.
 * if we check if the no has any factors form 2 to num-1 if there then not prime else prime.
 * 
 * Here i have optimiese the code by running the loop from 2 to sqrt(n).
 * as a no n = sqrt(n)*sqrt(n)
 * i run loop till sqrt(n) cause after this point the numbers start to repeat.
 */
import java.util.Scanner;
public class Prime_Number_Approach_3 {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number:");
        int n = sc.nextInt();
        boolean isPrime = true;  

        
        for(int i = 2; i <= Math.sqrt(n); i++) {
            if(n % i == 0) {
                isPrime = false;  
                break;  
            }
        }

        if (n < 2) {
            System.out.println("The number is not prime.");
        } else if (isPrime) {
            System.out.println("The number is prime.");
        } else {
            System.out.println("The number is not prime.");
        }
    }
}
