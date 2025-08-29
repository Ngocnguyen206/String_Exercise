package String_Exercise;
import java.util.Scanner;
public class Ex7_AcronymGenerator {
     public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a phrase: ");
        String[] words = sc.nextLine().trim().split("\\s+");

        StringBuilder acronym = new StringBuilder();
        for (String w : words) acronym.append(w.charAt(0));

        System.out.println("Acronym: " + acronym.toString().toUpperCase());
        sc.close();
    }
}
