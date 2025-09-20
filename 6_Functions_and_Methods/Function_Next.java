import java.util.*;
public class Function_Next {
    public static int New(int x, int y){
        int sum = x+y;
        return sum;
    }
    public static void main (String args []){
        Scanner sc = new Scanner (System.in);
        System.out.println("Enter two Numbers to Perform Addition");
        int a = sc.nextInt();
        int b = sc.nextInt();
        System.out.println(New(a,b));
    }
}
