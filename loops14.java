//Geometric progression

import java.util.Scanner;

public class loops14 {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter a");
        int a=sc.nextInt();
            System.out.print("Enter r");
        int r=sc.nextInt();
            System.out.print("Enter n");
        int n=sc.nextInt();
        int term=a;

        for(int i=0;i<n;i++){
        System.out.print(term+",");
        term=term*r;
        }
    }
    
}
