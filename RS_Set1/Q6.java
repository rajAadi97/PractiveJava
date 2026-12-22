package RS_Set1;

public class Q6 {
    public static void main(String[] args) {
        int num = 11;
        boolean flag = false;

        for(int i =2; i<num; i++){
            if(num%i==0){
                flag = false;
                break;
            }
            else{
                flag = true;
            }
        }

        System.out.println(num + " is prime? => "+ flag);
    }
}
