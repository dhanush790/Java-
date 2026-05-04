//GCD
import java.util.Scanner;
public class loops24 {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter a");
        int num1=sc.nextInt();
         System.out.print("Enter b");
        int num2=sc.nextInt();
        int a=num1;
        int b=num2;
        while(b!=0){
            int temp=b;
            b=a%b;
            a=temp;
        } System.out.print(a);

    } 
}
