import java.util.Scanner;

public class Print_Prime_No_Range {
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
    public static void range(int n){
        for (int i = 2; i <= n; i++){
            if(prime(i)==true){
                System.out.print(i+" ");
            }
        }
    }
    public static void main (String args[]){
        Scanner sc = new Scanner (System.in);
        System.out.println("Enter a number");
        int n = sc.nextInt();
        range(n);
    }
}
