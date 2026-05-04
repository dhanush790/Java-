//delete an element
public class array9 {
    public static void main(String[] args){
        int A[]={3,4,5,6,7,8};
        int n=6;
        for(int i=0;i<n;i++){
            System.out.print(A[i]+",");
           
        }
         System.out.println("");
         int index=2;
         for(int i=index;i<n-1;i++)
            A[i]=A[i+1];
            
            n--;
        for(int i=0;i<n;i++)
            System.out.print(A[i]+",");
         System.out.println("");
    }
}
