import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class Task12 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        ArrayList<Integer> odds = new ArrayList<>();
        ArrayList<Integer> evens = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            int num = sc.nextInt();
            if (num % 2 != 0) {
                odds.add(num);
            } else {
                evens.add(num);
            }
        }

        Collections.sort(odds);
        Collections.sort(evens, Collections.reverseOrder());

        ArrayList<Integer> result = new ArrayList<>(odds);
        result.addAll(evens);

        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < result.size(); i++) {
            if (i > 0) sb.append(" ");
            sb.append(result.get(i));
        }
        System.out.println(sb);

        sc.close();
    }
}