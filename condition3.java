//person is young or not
import java.util.Scanner;
public class condition3 {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        if(n>=14&&n<=55){
     System.out.print("Young");
        }else{
           
        }
        if(n<14||n>55){
      System.out.print("not young");
        }
    }
}
