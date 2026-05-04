//finding maximum element 
public class array6 {
    public static void main(String[] args){
    int A[]={3,4,5,6,2,12,9};
    int max1,max2;
    max1=max2=A[0];
    for(int i=0;i<A.length;i++){
        if(A[i]>max1){
             max2=max1;
            max1=A[i];
           
        }else if(A[i]>max2){
            max2=A[i];
        }
    }
       System.out.println(max2);
        
    }
}
