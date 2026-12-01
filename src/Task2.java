import java.util.Scanner;
import java.util.ArrayList;
public class Task2 {
    public static void main (String[]args) {
        Scanner in = new Scanner (System.in);
        int n = in.nextInt();
        ArrayList<String> words = new ArrayList<>();

        for(int i = 0; i < n; i++) {
            words.add(in.next());
        }
        int count = 0;
        for(String word : words) {
            if(word.startsWith("A")) {
                count++;
            }
        }
        System.out.println(count);
    }
}
