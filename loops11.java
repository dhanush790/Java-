//Reverse a number
import java.util.Scanner;

public class loops11 {
       public static void main(String[] args){
        Scanner sc =new Scanner(System.in);
        int n=sc.nextInt();
        int rev=0,r;

        while(n>0){
            r=n%10;
            rev=rev*10+r;
            n=n/10;
        }
        System.out.println("Reverse number:"+rev);
   }
}