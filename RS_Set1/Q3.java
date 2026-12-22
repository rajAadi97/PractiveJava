package RS_Set1;

import java.util.Scanner;

public class Q3 {
    public static void main(String[] args) {
        int fibLength;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Length of Fibonacci");
        fibLength=sc.nextInt();

        int[] numArr = new int[fibLength];
        numArr[0] = 0;
        numArr[1] = 1;
        int sum =0;
        System.out.println("0th Index " + numArr[0] );
                System.out.println("1st Index " + numArr[1] );
        for(int i =2; i<numArr.length; i++){
            numArr[i] = numArr[i-1] + numArr[i-2];
        System.out.println(i+"th" +" Index "+ numArr[i]);     
        }
       
    }
}
