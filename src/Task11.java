import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;

public class Task11 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        String line = br.readLine().trim();
        String[] parts = line.split("\\s+");

        ArrayList<Integer> numbers = new ArrayList<>();
        for (String p : parts) {
            numbers.add(Integer.parseInt(p));
        }

        Collections.sort(numbers);

        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < numbers.size(); i++) {
            if (i > 0) sb.append(" ");
            sb.append(numbers.get(i));
        }
        System.out.println(sb);
    }
}