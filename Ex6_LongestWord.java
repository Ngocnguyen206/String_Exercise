package String_Exercise;

import java.util.Scanner;
public class Ex6_LongestWord {
     public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a sentence: ");
        String[] words = sc.nextLine().split("\\s+");

        String longest = "";
        for (String w : words) {
            if (w.length() > longest.length()) longest = w;
        }

        System.out.println("Longest word: " + longest);
        sc.close();
    }
}
