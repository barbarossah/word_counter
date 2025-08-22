import java.lang.reflect.Array;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String text = input.nextLine();
        int count = input.nextInt();

        String[] arr= text.split(" ");
        int amount=0;
        String result="";
        signal:
        for(int i=0; i<arr.length; i++){
            for(int j=0; j<arr.length; j++){
                if(arr[i].equals(arr[j])){
                    amount++;
                    if(amount==count){
                        result=arr[i];
                        break signal;
                    }
                }
            }
        }
        System.out.println(result);
    }
}
