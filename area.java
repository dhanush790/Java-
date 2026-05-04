import java.util.Scanner;

public class area {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter b");
        int b = sc.nextInt();
        System.out.print("Enter h");
        int h = sc.nextInt();
        
        double area = 0.5 * b * h;  
        System.out.println("Area of Triangle: " + area);
    }
}
