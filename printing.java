
public class printing{
    public static void main(String[] args){
        //common
        int x=20;
        float y=12.56f;
        char z='A';
        System.out.printf("Hello %d %f %c World\n",x,y,z);
        //float
        float a=3.45f;
        System.out.printf("%6.2f",a);
        //string
        String str="java";
        System.out.printf("%20s",str);
        
        String str1="java";
        String str2=new String("java");
        System.out.println(str1==str2);

    }
}
     