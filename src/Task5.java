import java.util.Scanner;
import java.util.ArrayList;
public class Task5 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        int n = in.nextInt();
        ArrayList<Integer> numbers = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            numbers.add(in.nextInt());
        }
        int last = numbers.get(n - 1);

        for (int i = n - 1; i > 0; i--) {
            numbers.set(i, numbers.get(i - 1));
        }

        numbers.set(0, last);

        for (int num : numbers) {
            System.out.print(num + " ");
        }
    }
}



