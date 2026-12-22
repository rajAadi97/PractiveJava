package RS_Set1;

public class Q8 {
    public static void main(String[] args) {
        int num1 = 11;
        int num2 = 22;
        System.out.println("Before Swapping==>> " + "num1 =>"+ num1 + " num2 => "+ num2 );
        num1 = num1 + num2;
        num2 = num1 - num2;
        num1 = num1 - num2;
        System.out.println("After Swapping==>> " + "num1 =>"+ num1 + " num2 => "+ num2 );
        

    }
}
