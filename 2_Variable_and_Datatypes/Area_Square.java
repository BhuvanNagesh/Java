import java.util.*;
public class Area_Square {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the side of the square");
        int s = sc.nextInt();
        double area = s*s;
        System.out.println("The area of the square of side "+s+" is: "+area);
    }
}
