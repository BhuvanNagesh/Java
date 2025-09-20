
import java.util.Scanner;

public class Averace_of_25_Score {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        double marks,sum,s=0;
        for(int i=1;i<=25;i++){
            System.out.println("Enter the "+i+" no. marks");
            marks = sc.nextDouble();
            s=s+marks;
        }
        double avg=s/25;
        System.out.println("The average of 25 marks is: "+avg);
    }
}
