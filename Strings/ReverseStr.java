package Strings;
/*WAP to reverse a given String
4
WAP to check if a given String is Palindrome or not */
public class ReverseStr {
    public static void main(String[] args) {
        String orgStr = "ONO";
        String revStr="";

        for(int i=orgStr.length()-1; i>=0; i-- ){
            revStr+= orgStr.charAt(i);
        }

        System.out.println(revStr);

        if(revStr.equals(orgStr)){
            System.out.println("Palindrome Str");
        }
        else{
            System.out.println("Not Palindrome");
        }
    }
}
