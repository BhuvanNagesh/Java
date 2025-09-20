import java.util.*;
public class Prime_No_Approach_2 {
    public static boolean prime(int n){
        boolean isprime = true;
        if(n==2){
            System.out.println("The No is Prime");
        }
        else{
            for(int i=2;i<Math.sqrt(n);i++){
                if(n%i==0){
                    isprime=false;
                }
            }
        }
        return isprime;
    }
    public static void main (String args []){
        Scanner sc = new Scanner (System.in);
        System.out.println("Enter a number");
        int n = sc.nextInt();
        if(prime(n)){
            System.out.println("The No is Prime");
        }
        else{
            System.out.println("The No is not Prime");
        }
    }
}
