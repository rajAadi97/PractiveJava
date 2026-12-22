package RS_Set1;

public class Q4 {
    public static void main(String[] args) {
        int numToCheck = 371;
        int tempNum = numToCheck;
        double result = 0;

        while (tempNum!=0) {
            int n = tempNum%10;
            result += Math.pow(n, 3);
            tempNum=tempNum/10;
        }
        
        if(result==numToCheck){
            System.out.println("Armstrong Number");
        }
        else{
            System.out.println("Not Armstrong");
        }
    }
}
