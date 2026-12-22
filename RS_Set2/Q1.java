package RS_Set2;

public class Q1 {
    
    public static void convertNumToChar(String inputStr){
        for(int i=0;i<inputStr.length();i++){
            if(Character.isAlphabetic(inputStr.charAt(i))){
                System.out.print(inputStr.charAt(i));
            }
            else{
                int num = Character.getNumericValue(inputStr.charAt(i));
                for(int j=1;j<num;j++){
                    System.out.print(inputStr.charAt(i-1));
                }
            }
        }
    }


    public static void main(String[] args) {
        convertNumToChar("a2b3c4");
    }
}
