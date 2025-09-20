import java.util.*;
public class While_Sum_n_Natural_No {
    public static void main (String args []){
        Scanner sc = new Scanner (System.in);
        int c = 1;
        System.out.println("Enter a Number");
        int n = sc.nextInt();
        int sum=0;
        while(c<=n){
            sum = sum+c;
            c++;
        }
        System.out.println("The Sum of the First n Natural No. is: "+sum);
    }
}
