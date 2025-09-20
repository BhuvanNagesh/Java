import java.util.*;
public class Binomial_Coefficient {
    public static int factorial(int n){
        int fact=1;
        for(int i=1; i<=n;i++){
            fact = fact*i;
        }
        return fact;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the value of n and r");
        int n = sc.nextInt();
        int r = sc.nextInt();
        System.out.println("The binomial Coefficient is: "+(factorial(n)/(factorial(r)*factorial(n-r))));
    }
}
