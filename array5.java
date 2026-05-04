//Searching an element
import java.util.Scanner;
public class array5 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int A[] = {3,4,5,6,7,7,3,4,5};
        int key;
        System.out.println("Enter a key");
        key = sc.nextInt();

        for(int i = 0; i < A.length; i++) {
            if(key == A[i]) {
                System.out.println("Element found at " + i);
                System.exit(0);
            }
        }
    }
}

