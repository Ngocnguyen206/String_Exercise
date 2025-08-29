package String_Exercise;
import java.util.Scanner;
public class Ex2_CapitalizeName {
     public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter full name: ");
        String fullName = sc.nextLine().trim();

        String[] words = fullName.split("\\s+");
        StringBuilder result = new StringBuilder();
        for (String word : words) {
            result.append(word.substring(0,1).toUpperCase())
                  .append(word.substring(1).toLowerCase())
                  .append(" ");
        }

        System.out.println("Normalized name: " + result.toString().trim());
        sc.close();
    }
}
   
