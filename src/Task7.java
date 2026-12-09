import java.util.ArrayList;
import java.util.Scanner;

public class Task7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        ArrayList<Integer> numbers = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            numbers.add(sc.nextInt());
        }

        ArrayList<Integer> unique = new ArrayList<>();
        for (int num : numbers) {
            if (!unique.contains(num)) {
                unique.add(num);
            }
        }

        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < unique.size(); i++) {
            if (i > 0) sb.append(" ");
            sb.append(unique.get(i));
        }
        System.out.println(sb);

        sc.close();
    }
}
