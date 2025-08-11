// This program reverses the words in a given sentence

package patterns;
import java.util.Scanner;

public class pattern18 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a sentence: ");
        String input = scanner.nextLine();

        String[] words = input.split(" ");
        StringBuilder result = new StringBuilder();
        for (String word : words) {
            if (word.length() >= 5) {
                result.append(new StringBuilder(word).reverse());
            } else{
                result.append(word);
            }
            result.append(" ");
        }
        System.out.println("Output: " + result.toString().trim());
    }
}