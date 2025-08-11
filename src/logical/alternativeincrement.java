// This program demonstrates an alternative increment pattern

package logical;
public class alternativeincrement {
    public static void main(String[] args) {
        int num = 2;
        boolean addThree = true;

        for (int i = 0; i < 8; i++) {
            System.out.print(num + " ");
            if (addThree) {
                num += 3;
            } else {
                num += 2;
            }
            addThree = !addThree;
        }
    }
}