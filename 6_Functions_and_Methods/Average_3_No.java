import java.util.*;
public class Average_3_No {
    public static double average(int x,int y,int z){
        double average = (x+y+z)/3;
        return average;
    }
    public static void main (String args []){
        Scanner sc = new Scanner (System.in);
        System.out.println("Enter three no.");
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();
        double avg = average(a,b,c);
        System.out.println("The Average is "+avg );
    }
}
