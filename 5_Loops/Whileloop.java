import java.util.*;
public class Whileloop {
    public static void main (String args []){
        Scanner sc = new Scanner (System.in);
        System.out.println("Enter a number");
        int n = sc.nextInt();
        int counter = 0;
        while(counter<=n){
            System.out.print(counter+" ");
            counter=counter+1;
        }
    }
}