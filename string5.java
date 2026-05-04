//remove special characters from string
public class string5 {
    public static void main(String[] args){
        String str = "a!B$c&4!s";
        System.out.println(str.replaceAll("[^a-zA-Z0-9]", "")); 

        //Remove extra spaces from string
        String str1 = "a b c d e f g h i j k l m n";
        System.out.println(str1.replaceAll("\\s+",""));

        //number of words in a string
        String str2="Dhanush  vijay  surya  Ajith";
        str2=str2.replaceAll("//s+", "").trim();
        String words[]=str2.split("\\s");
        System.out.println(words.length);
        
    }
}
