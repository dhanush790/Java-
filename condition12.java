//Make a menu driven program for arithmetic operations
import java.util.Scanner;

public class condition12 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Menu");
        System.out.println("-----");
        System.out.println("Add");
        System.out.println("Sub");
        System.out.println("Mul");
        System.out.println("Div");

        System.out.println("Enter 2 numbers");
        int num1=sc.nextInt();
         int num2=sc.nextInt();
         sc.nextLine();
         System.out.println("Enter a operation");
         String option=sc.nextLine();

         switch(option){
            case "Add":System.out.println(num1+num2);
            break;
             case "Sub":System.out.println(num1-num2);
            break;
             case "Mul":System.out.println(num1*num2);
            break;
             case "Div":System.out.println(num1/num2);
            break;

                 }

        }
}
