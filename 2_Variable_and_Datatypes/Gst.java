import java.util.*;
public class Gst {
    public static void main(String args []){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the cost of 3 items");
        double a = sc.nextDouble();
        double b = sc.nextDouble();
        double c = sc.nextDouble();
        double total = a+b+c;
        double gst_amount = (18/100)*total;
        double finall = total+gst_amount;
        System.out.println("The Final payable amount is: "+finall);
    }
}
