//switch name of a day based on number
import java.util.Scanner;
public class condition9{
    public static void main(String[] args){
    Scanner sc=new Scanner(System.in);
    int n=sc.nextInt();
    switch(n)
    {
        case 1:System.out.print("monday");
        break;
        case 2:System.out.print("tuesday");
        break;
        case 3:System.out.print("wednesday");
        break;
        case 4:System.out.print("thursday");
        break;
        case 5:System.out.print("friday");
        break;
        case 6:System.out.print("satuarday");
        break;
         case 7:System.out.print("sunday");
        break;
    }
    }
}