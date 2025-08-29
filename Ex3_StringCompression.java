package String_Exercise;

import java.util.Scanner;

public class Ex3_StringCompression {
     public static void main(String[] args) {
         try (Scanner sc = new Scanner(System.in)) {
             System.out.print("Enter a string: ");
             String input = sc.nextLine();
             
             StringBuilder result = new StringBuilder();
             int count = 1;
             for (int i = 0; i < input.length(); i++) {
                 if (i == input.length() - 1 || input.charAt(i) != input.charAt(i+1)) {
                     result.append(input.charAt(i)).append(count);
                     count = 1;
                 } else count++;
             }
             
             System.out.println("Compressed: " + result.toString());
         }
    }
}
