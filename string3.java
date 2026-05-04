//if the email id is on gmail
//username and domain name from email
public class string3 {
    public static void main(String[] args) {
        String str1="dhanush@gmail.com";
        int i=str1.indexOf("@");
        String uname=str1.substring(0,i);
        String domain=str1.substring(i+1,str1.length());

        System.out.println("Username:"+uname);
        System.out.println("Domain:"+domain);


    }
}

