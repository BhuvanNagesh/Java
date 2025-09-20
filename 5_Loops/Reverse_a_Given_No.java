import java.util.*;
public class Reverse_a_Given_No {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a Number to Reverse");
        int n = sc.nextInt();
        int r=0;
        while(n>0){
            int d=n%10;
            r=r*10+d;
            n=n/10;
        }
        System.out.println("The Reverse of a Number is: "+r);
    }
}
