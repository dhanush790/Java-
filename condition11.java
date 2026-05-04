//display the type of the website
import java.util.Scanner;

public class condition11 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter Domain name");
        String domain=sc.nextLine();
        String ext=domain.substring(domain.lastIndexOf(".")+1);
        switch(ext)
        {
            case "com":System.out.print("commercial");
            break;
            case "org":System.out.print("organization");
            break;
            case "gov":System.out.print("government");
            break;
            case "net":System.out.print("network");
            break;
        }
    }
}
