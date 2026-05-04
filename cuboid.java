import java.util.*;

public class cuboid {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int l, b, h;

        System.out.println("Enter the length of the cuboid:");
        l = sc.nextInt();

        System.out.println("Enter the breadth of the cuboid:");
        b = sc.nextInt();

        System.out.println("Enter the height of the cuboid:");
        h = sc.nextInt();

        int area = 2 * (l * b + b * h + h * l);
        int vol = l * b * h;

        System.out.println("Surface Area of Cuboid = " + area);
        System.out.println("Volume of Cuboid = " + vol);
    }
}
