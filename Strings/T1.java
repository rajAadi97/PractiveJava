package Strings;
/*WAP to get a character from the given String
2
WAP to iterate over characters in a String */
public class T1 {
    public static void main(String[] args) {
        String str = "Aaditya";
        System.out.println("Char at index 2 -"+str.charAt(2));
        for(int i=0; i<str.length();i++){
            System.out.println(str.charAt(i));
        }
    }
}
