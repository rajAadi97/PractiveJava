package RS_Set1;

import java.util.function.Predicate;

public class Q1 {
    
    public static void main(String[] args){
        String orgStr = "RahulShettyAcademy";
        String revStr = "";
        for(int i=orgStr.length()-1;i>=0;i--){
            revStr+=orgStr.charAt(i);
        }
      System.out.println("Reversed String "+revStr);  
    }

//    Predicate<String> prStr = s -> s.length();
}
