//String matching
public class expression {
    public static void main(String[] args){
        String str1="abc";
        System.out.print(str1.matches("a"));
        String str2="3";
        System.out.print(str2.matches("[a-z0-9]"));
        //digit
        String str3="5";
        System.out.print(str3.matches("\\w"));
    }

}
