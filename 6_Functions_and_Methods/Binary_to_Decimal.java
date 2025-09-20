import java.util.*;
public class Binary_to_Decimal {
    public static void bintodec (int n){
        int pow = 0;
        int decnum = 0;
        while(n>0){
            int last = n%10;
            decnum=decnum+(last*(int)Math.pow(2,pow));
            pow++;
            n=n/10;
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
