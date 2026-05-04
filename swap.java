public class swap {
    public static void main(String[] args){
        int a=15,b=10;
        a=a^b;
        b=a^b;
        a=a^b;
        System.out.print("a="+a);
        System.out.print("b="+b);
    }
    
}
