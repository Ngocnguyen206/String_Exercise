
package String_Exercise;
public class Ex5_UrlParser {
    public static void main(String[] args) {
        String url = "https://dtu.edu.vn/portals/0/home.aspx";

        int i = url.indexOf("://");
        String protocol = url.substring(0, i);
        int j = url.indexOf("/", i + 3);
        String domain = url.substring(i + 3, j);
        String path = url.substring(j);

        System.out.println("Protocol: " + protocol);
        System.out.println("Domain: " + domain);
        System.out.println("Path: " + path);
    }
}
