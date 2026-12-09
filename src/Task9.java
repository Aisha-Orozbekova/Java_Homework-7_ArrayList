import java.util.ArrayList;
import java.util.Scanner;

public class Task9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Integer> positives = new ArrayList<>();

        while (true) {
            int num = sc.nextInt();
            if (num == 0) break;
            if (num > 0) positives.add(num);
        }

        StringBuilder sb = new StringBuilder();
        for (int i = positives.size() - 1; i >= 0; i--) {
            sb.append(positives.get(i));
            if (i > 0) sb.append(" ");
        }
        System.out.println(sb);

        sc.close();
    }
}