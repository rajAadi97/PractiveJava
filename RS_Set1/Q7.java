package RS_Set1;

import java.util.HashMap;
import java.util.Set;

public class Q7 {
    
    static void countCharInString(String inputStr){
        HashMap<Character, Integer> haspMap_Str = new HashMap<>();
      char[] strArray=  inputStr.toCharArray();
      for(char c:strArray){
        if(haspMap_Str.containsKey(c)){
            haspMap_Str.put(c, haspMap_Str.get(c)+1);
        }
        else{
            haspMap_Str.put(c, 1);
        }
      }
      System.out.println(haspMap_Str);

      Set<Character> keys = haspMap_Str.keySet();
      for(char key:keys){
        if(haspMap_Str.get(key)>1){
            System.out.println(key+" "+haspMap_Str.get(key));
        }
      }
    }

    public static void main(String[] args) {
        countCharInString("AadityaRajj");
    }
}
