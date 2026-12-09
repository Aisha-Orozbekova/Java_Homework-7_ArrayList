import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class Task10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        ArrayList<String> words = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            String word = sc.next();
            if (word.length() >= 4) {
                words.add(word);
            }
        }

        Collections.sort(words);

        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < words.size(); i++) {
            if (i > 0) sb.append(" ");
            sb.append(words.get(i));
        }
        System.out.println(sb);

        sc.close();
    }
}