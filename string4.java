//a number is binary or not
public class string4 {
    public static void main(String[] args){
        int b=1000110;
        String str=String.valueOf(b);
        System.out.println(str.matches("[0,1]+"));
     //hexadecimal or not
     String str1="B234AZ";
     System.out.println(str1.matches("[0-9A-F]"));
     //date format
     String d="01/12/2000";
     System.out.println(d.matches("[0-9]{2}/[0-9]{2}/[0-9]{4}"));
    }
}
