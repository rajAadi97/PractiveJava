package Strings;
//WAP to count the number of words in a String
public class T5 {

    public static int countOfWords(String str){
       
       if(str == null || str.isEmpty()){
        return 0;

       }
     String[] words=  str.trim().split(" ");       
       return words.length;
    }
    
    public static void main(String[] args) {
        String text = "Hello this is a program to count no of words";
        System.out.println(countOfWords(text));


        String str1 = "One";
        String str2 = "oNE";
        System.out.println(str2.compareTo(str1));;
    }
}
