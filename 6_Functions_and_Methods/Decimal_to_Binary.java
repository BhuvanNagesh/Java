import java.util.*;
public class Decimal_to_Binary {
    public static void bintodec (int n){
        int pow = 0;
        int decnum = 0;
        while(n>0){
            int last = n%2;
            decnum=decnum+(last*(int)Math.pow(10,pow));
            pow++;
            n=n/2;
        }
        System.out.println("The no. is "+decnum);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a Decimal No.");
        int n = sc.nextInt();
        bintodec(n);
    }
}
