import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.StringTokenizer;

public class Task15 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int n = Integer.parseInt(br.readLine().trim());
        StringTokenizer st = new StringTokenizer(br.readLine());

        ArrayList<long[]> points = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            long x = Long.parseLong(st.nextToken());
            points.add(new long[]{x, i + 1});
        }

        points.sort((a, b) -> Long.compare(a[0], b[0]));

        long minDist = Long.MAX_VALUE;
        int idx1 = 0, idx2 = 0;
        for (int i = 0; i < n - 1; i++) {
            long dist = points.get(i + 1)[0] - points.get(i)[0];
            if (dist < minDist) {
                minDist = dist;
                idx1 = (int) points.get(i)[1];
                idx2 = (int) points.get(i + 1)[1];
            }
        }

        System.out.println(minDist);
        System.out.println(Math.min(idx1, idx2) + " " + Math.max(idx1, idx2));
    }
}