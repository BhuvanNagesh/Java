/*
 * Using the concept where prime number is a number having only 2 factors 1 and itself.
 * if we check if the no of factors of a no is 2 then prime else no prime.
 */
import java.util.*;
public class Prime_Number_Approach_1 {
    public static void main (String args[]){
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter a number");
        int n = sc.nextInt();
        int c=0;
        for(int i=1;i<=n;i++){
            if(n%i==0){
                c++;
            }
        }
        if(c==2){
            System.out.println("The no is Prime No");
        }
        else{
            System.out.println("The no is Not Prime No");
        }
    }
}
