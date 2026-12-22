package RS_Set1;

public class Q2 {
    public static void main(String[] args) {
        String str1 = "String 1";
        String str2 = "String 2";
/* 
        String str3 ="";
        str3 = str1;
        str1 = str2;
        str2 = str3;

        System.out.println(str1);
                System.out.println(str2);
                        System.out.println(str3);
*/
                        //approach 2
    str1 = str1 + str2;
    str2 = str1.substring(0, str1.length()-str2.length());
    str1 = str1.substring(str2.length());   
    
    System.out.println("Str1 ="+ str1 + "Str 2 ="+ str2 + "<== approach 2");
    }


    // approach 2
    
}
