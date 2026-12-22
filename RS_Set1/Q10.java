package RS_Set1;

public class Q10 {
    
    public static  int getCountOfUpperCase(String inputStr){

        int counter = 0;

        for(int i=0;i<inputStr.length();i++){
            if(inputStr.charAt(i)>='A' && inputStr.charAt(i)<='Z'){
                counter++;
            }
        }
        return counter;
    }


    public static void main(String[] args) {
       System.out.println(        getCountOfUpperCase("MahendraSinghDhoni")); 

    }
}
