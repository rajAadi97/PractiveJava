package RS_Set1;

import java.util.Scanner;

//reverse char array
public class Q9 {
    public static void main(String[] args) {
        char[] charArr = {'a','b','c','d','e','f'};
        int left = 0;
        int right = charArr.length-1;
        while (left<right) {
            char c = charArr[left];
            charArr[left] = charArr[right];
            charArr[right] = c;

            left++;
            right--;

        }

        System.out.println(charArr);
    }


}
