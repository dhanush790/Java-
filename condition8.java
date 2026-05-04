import java.util.Scanner;
public class condition8 {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
            System.out.println("Enter the url");
        String url=sc.nextLine();
        String protocol=url.substring(0,url.indexOf(":"));
        if(protocol.equals("http")){
            System.out.println("The url is http");
            
        }else if(protocol.equals("ftp")){
            System.out.println("The url is ftp");
        }
      String ext=url.substring(url.lastIndexOf("."));
      if(ext.equals(".com")){
        System.out.println("The url is a commercial");

      }else if(ext.equals(".org")){
        System.out.println("The url is a organization");
      }else if(ext.equals(".net")){
        System.out.println("The url is a network");
      }
      sc.close();
    }
}
