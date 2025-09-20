import java.util.*;
public class Print_Reverse_of_No {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a Number to Reverse");
        int n = sc.nextInt();
        while(n!=0){
            int r =n%10;
            System.out.print(r);
            n=n/10;
        }
    }
}
