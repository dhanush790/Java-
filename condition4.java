//grades for given marks
import java.util.Scanner;
public class condition4 {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
       
        System.out.print("mark1:");
        int m1=sc.nextInt();
        
          System.out.print("mark2:");
           int m2=sc.nextInt();
          
           System.out.print("mark3:");
           int m3=sc.nextInt();
                                   
        int total=m1+m2+m3;
        int avg=total/3;
        if(avg>=70){
            System.out.print("Grade A");
        }else if(avg>=60&&avg<70){
            System.out.print("Grade B");

        }else if(avg>=50&&avg<60){
            System.out.print("Grade C");
        }else if(avg>=40&&avg<50){
            System.out.print("Grade D");
        }else{
            System.out.print("Fail");
        }
        
    }
}
