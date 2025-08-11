// This program reverses the words in a given sentence

package logical;
import java.util.Scanner;

public class reverse_num {
    private static String reverse(String word){
        return new StringBuilder(word).reverse().toString();
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a sentence:");
        String line = sc.nextLine();
        sc.close();
        String[] words = line.split("\\s+");
        StringBuilder result = new StringBuilder();

        for (int i = 0; i < words.length; i++) {
            String word = words[i];
            if (word.length() >= 5) {
                word = reverse(word);
            }
            result.append(word);
            if (i < words.length - 1) {
                result.append(" ");
            }
        }
        System.out.println(result.toString());
    }
}