public class Call_by_Value_Desired {
    public static void swap(int a,int b){
        int temp;
        temp = a;
        a = b;
        b = temp;
        System.out.println("a is "+a+" b is "+b);
    }
    public static void main(String[] args) {
        int a = 5;
        int b = 10;
        swap(a,b);
    }
}
