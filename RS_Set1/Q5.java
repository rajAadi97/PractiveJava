package RS_Set1;

public class Q5 {
    public static void main(String[] args) {
        int num = 555;
        double sum = 0;
        int actNum = num;
        
        while (actNum!=0) {
            int n=actNum%10;
            sum = sum + n;
            actNum = actNum/10;
        }
        System.out.println("Sum of all digits of "+ num + " is "+ sum);
    }
}
