import java.util.Scanner;

public class Fever_check {
    public static void main(String args []){
        Scanner sc = new Scanner (System.in);
        System.out.println("Enter the Temperature");
        double temp = sc.nextDouble();
        if(temp>100.0){
            System.out.println("You are having Fever");
        }
        else{
            System.out.println("you are not having fever");
        }
    }
}
