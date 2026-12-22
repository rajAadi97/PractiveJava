package Strings;
//WAP to add characters to a String
public class T4 {
    public static void main(String[] args) {
        String orgStr = "MakeEasy";
        String toInsert = "Java";

       int index = 4;

     String result=  orgStr.substring(0, index) + toInsert + orgStr.substring(index);
        System.out.println(result);
    }
}

//test
