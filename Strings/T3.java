package Strings;
//WAP to print even length words in a given String
public class T3 {
    public static void main(String[] args) {
    String str = " This is a sample even stri str";
    String[] splitStr=str.split(" ");

    for(String sample:splitStr){
      //  System.out.println(sample);
        if(sample.length()%2==0){
            System.out.println(sample + " is a even str ");
        }
        else{
            System.out.println(sample + " is a odd str");
        }
    }
    }
}
