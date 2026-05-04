//leap year
import java.util.Scanner;

public class condition6 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
    System.out.print("Enter a year");
    int year=sc.nextInt();
    if(year%400==0){
        }else if(year%100==0){
       }else if(year%4==0){
        System.out.print("It is a leap year");
       }else{
        System.out.print("It is not a leap year");
       }

    }
}
