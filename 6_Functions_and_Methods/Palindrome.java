import java.util.*;
public class Palindrome {
    public static void palindrome(int n){
        int copy=n;
        int r = 0;
        while(n!=0){
            int d = n%10;
            r = r*10+d;
            n=n/10; 
        }
        if(r==copy){
            System.out.println("The no is palindrome");
        }
        else{
            System.out.println("The no is not palindrome");
        }
    }
    public static void main(String[] args) {
        {
            Scanner sc = new Scanner(System.in);
            System.out.println("Enter a Number");
            int n = sc.nextInt();
            palindrome(n);
        }
    }
}