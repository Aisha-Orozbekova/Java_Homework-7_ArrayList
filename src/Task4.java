
import java.util.ArrayList;
import java.util.Scanner;
public class Task4 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        int n = in.nextInt();
        ArrayList<Double> numbers = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            numbers.add(in.nextDouble());
        }

        int count = 0;
        double sum = 0;

        for (double num : numbers) {
            if (num < 0) {
                count++;
                sum += num;
            }
        }

        System.out.printf("%d %.2f%n", count, sum);
    }
}
