//Amstrong number
import java.util.*;
public class loops10 {
    public static void main(String[] args){
        Scanner sc =new Scanner(System.in);
        int n=sc.nextInt();
        int sum=0;
        int m=n;
        while(n>0){
            int r=n%10;
            n=n/10;
            sum=sum+r*r*r;
            

        }
        System.out.print(sum);
        if(sum==m){
            System.out.print("Amstrong number");
        }else{
            System.out.print("Not a amstrong number");
        }

    }
}
